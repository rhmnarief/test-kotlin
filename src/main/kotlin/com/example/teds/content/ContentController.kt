package com.example.teds.content

import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.*
import org.springframework.web.multipart.MultipartFile
import java.io.File
import java.nio.file.Files
import java.nio.file.Paths
import java.nio.file.StandardCopyOption

@Controller
class ContentController
    (
            private val contentService: ContentService
    )
{

    @GetMapping("/")
    fun index(model: Model): String {
        model.addAttribute("contents", contentService.findAll())
        model.addAttribute("pageTitle", "C Bikes | Homepage")
        return "homepage"
    }

    @GetMapping("/detail/{id}")
    fun detail(@PathVariable id: Long, model: Model): String {
        val content :Content ?  =contentService.findById(id)
        if (content === null) {
            // you may redirect or show a 404 page
            return "homepage"
        }

        model.addAttribute("content", content)
        model.addAttribute("pageTitle", "C Bikes | ${content.title}")

        return "detailpage"
    }

    @GetMapping("/form")
    fun formCreate(model: Model): String {
        model.addAttribute("content", Content())
        model.addAttribute("pageTitle", "C Bikes | Create")
        return "formpage"
    }

    @GetMapping("/form/{id}")
    fun formEdit(@PathVariable id: Long, model: Model): String {
        val content = contentService.findById(id)
        model.addAttribute("content", content)
        model.addAttribute("pageTitle", "C Bikes | Edit")
        return "formpage"
    }

    @PostMapping("/save")
    fun save(
        @ModelAttribute content: Content,
        @RequestParam("imageFile") imageFile: MultipartFile
    ): String {
        // Save uploaded file
        if (!imageFile.isEmpty) {
            val filename = System.currentTimeMillis().toString() + "_" + imageFile.originalFilename
            val uploadDir = Paths.get("src/main/resources/static/uploads")
            if (!Files.exists(uploadDir)) Files.createDirectories(uploadDir)
            imageFile.inputStream.use { input ->
                Files.copy(input, uploadDir.resolve(filename), StandardCopyOption.REPLACE_EXISTING)
            }
            content.imagePath = "/uploads/$filename"
        }

        contentService.save(content)
        return "redirect:/"
    }
    @DeleteMapping("/delete/{id}")
    fun deleteContent(@PathVariable id: Long): String {
        val content: Content? = contentService.findById(id)

        if (content != null) {
            // Delete image if exists
            content.imagePath?.let { path ->
                val file = File(path)
                if (file.exists()) file.delete()
            }

            // Delete content from DB
            contentService.delete(id)
        }

        return "redirect:/"
    }

}