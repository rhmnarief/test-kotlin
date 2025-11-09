package com.example.teds.config

import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Bean

@Configuration
class ThymeleafConfig {

    @Bean
    fun utilityBean() = TextUtils()   // <-- this name is important!
}
