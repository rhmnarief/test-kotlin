package com.example.teds.content
import jakarta.persistence.*

@Entity
data class Content(

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    var title: String = "",

    @Column(columnDefinition = "TEXT")
    var description: String? = null,

    var imagePath: String? = null
)
