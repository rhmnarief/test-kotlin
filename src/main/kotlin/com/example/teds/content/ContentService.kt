package com.example.teds.content

import org.springframework.stereotype.Service

@Service
class ContentService (private val contentRepo: ContentRepository) {
    fun findAll(): List<Content> = contentRepo.findAll()
    fun save(content: Content) = contentRepo.save(content)
    fun findById(id: Long) : Content ? = contentRepo.findById(id).orElse(null)
    fun delete(id: Long) = contentRepo.deleteById(id)
}