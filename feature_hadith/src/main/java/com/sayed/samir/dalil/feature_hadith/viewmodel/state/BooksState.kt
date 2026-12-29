package com.sayed.samir.dalil.feature_hadith.viewmodel.state

import com.sayed.samir.dalil.domain.remote.models.hadith.HadithBooksEntity

sealed class BooksState {
    object Loading: BooksState()
    data class Success(val books: HadithBooksEntity): BooksState()
    data class Failed(val error: String): BooksState()
}