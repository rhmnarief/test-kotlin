package com.example.teds

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class TedsApplication

fun main(args: Array<String>) {
	runApplication<TedsApplication>(*args)
}
