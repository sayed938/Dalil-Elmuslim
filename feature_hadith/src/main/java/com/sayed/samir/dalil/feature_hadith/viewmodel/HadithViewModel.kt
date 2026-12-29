package com.sayed.samir.dalil.feature_hadith.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sayed.samir.dalil.data.utils.hadithBooksData
import com.sayed.samir.dalil.domain.remote.models.hadith.Chapters
import com.sayed.samir.dalil.domain.remote.usecases.hadith.HadithBooksUseCase
import com.sayed.samir.dalil.feature_hadith.viewmodel.state.BooksState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HadithViewModel @Inject constructor(
    private val hadithBooksUseCase: HadithBooksUseCase,
    saveStateHandle: SavedStateHandle
) :
    ViewModel() {
    private val _hadithBooksState = MutableStateFlow<BooksState>(BooksState.Loading)
    val hadithBooksState = _hadithBooksState.asStateFlow()
    private val _chapterData =
        MutableStateFlow<List<Chapters>>(emptyList())
    private val _searchedChapterData =
        MutableStateFlow<List<Chapters>>(emptyList())
    val chapterData: StateFlow<List<Chapters>> = _chapterData.asStateFlow()
    val bookNum = saveStateHandle.getMutableStateFlow("bookNum", 1)

    init {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                _hadithBooksState.value =
                    BooksState.Success(hadithBooksUseCase.getHadithBooksRepoUseCase(hadithBooksData[bookNum.value - 1].bookSlug))
            } catch (e: Exception) {
                _hadithBooksState.value = BooksState.Failed("Loading books failed :" + e.message)
            }
        }
    }

    fun setBooksData(data: List<Chapters>) {
        _chapterData.update { data }
    }

    fun updateList(searchQuery: String): List<Chapters> {
        return _chapterData.value.filter { chapter ->
            chapter.chapterArabic.contains(
                searchQuery
            )
        }

    }
}