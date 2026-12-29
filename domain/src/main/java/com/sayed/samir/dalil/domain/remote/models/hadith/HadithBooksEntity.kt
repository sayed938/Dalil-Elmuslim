package com.sayed.samir.dalil.domain.remote.models.hadith

data class HadithBooksEntity(val status: Int, val message: String, val chapters: List<Chapters>)
data class Chapters(
    val id: Int,
    val chapterNumber: Int,
    val chapterEnglish: String,
    val chapterUrdu: String,
    val chapterArabic: String,
    val bookSlug: String
)