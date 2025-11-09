package com.example.teds.error

import org.springframework.boot.web.servlet.error.ErrorController
import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.ui.Model
import jakarta.servlet.http.HttpServletRequest

@Controller
class CustomErrorController : ErrorController {

//    @RequestMapping("/error")
//    fun handleError(request: HttpServletRequest, model: Model): String {
//        val status = request.getAttribute("javax.servlet.error.status_code") as Int?
//        model.addAttribute("status", status)
//        model.addAttribute("message", when (status) {
//            404 -> "Page not found!"
//            500 -> "Internal server error!"
//            else -> "Unexpected error occurred."
//        })
//        return "error/error"
//    }
}
