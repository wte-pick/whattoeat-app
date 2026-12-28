package com.rubp.whattoeat.core.theme.language

enum class Language {
    CHINESE,
    ENGLISH;

    fun toWteStrings(): WteStrings = when (this) {
        CHINESE -> WteChineseStrings
        ENGLISH -> WteEnglishStrings
    }

    companion object {
        val DEFAULT = CHINESE
    }
}