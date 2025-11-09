package com.example.teds.config

class TextUtils {
    fun truncate(text: String?, length: Int = 15): String {
        if (text == null) return ""
        return if (text.length > length) text.substring(0, length) + "..."
        else text
    }
}