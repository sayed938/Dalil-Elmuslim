package com.sayed.samir.dalil.domain.remote.models.hadith

import com.google.gson.annotations.SerializedName

data class HadithDetailsEntity(
    val status: Int,
    val message: String,
    val hadiths: Hadiths
)

data class Hadiths(
    val current_page: Int,
    val data: List<Hadith>,
    @SerializedName("first_page_url")
    val firstPageUrl: String?,

    val from: Int?,

    @SerializedName("last_page")
    val lastPage: Int,

    @SerializedName("last_page_url")
    val lastPageUrl: String?,

    val links: List<HadithPageLink>,

    @SerializedName("next_page_url")
    val nextPageUrl: String?,

    val path: String?,

    @SerializedName("per_page")
    val perPage: Int,

    @SerializedName("prev_page_url")
    val prevPageUrl: String?,

    val to: Int?,
    val total: Int
)

data class Hadith(
    val id: Int,
    val hadithNumber: String,
    val englishNarrator: String,
    val hadithEnglish: String,
    val hadithUrdu: String,
    val urduNarrator: String,
    val hadithArabic: String,
    val headingArabic: String?,
    val headingUrdu: String?,
    val headingEnglish: String?,

    val chapterId: Int,
    val bookSlug: String,
    val volume: Int,
    val status: String,

    val book: HadithBook,
    val chapter: HadithChapter

)

data class HadithBook(
    val id: Int,
    val bookName: String,
    val writerName: String,
    val aboutWriter: String?,
    val writerDeath: String,
    val bookSlug: String
)

data class HadithChapter(
    val id: Int,
    val chapterNumber: Int,
    val chapterEnglish: String,
    val chapterUrdu: String,
    val chapterArabic: String,
    val bookSlug: String
)
data class HadithPageLink(
    val url: String?,
    val label: String,
    val page: Int?,
    val active: Boolean
)
