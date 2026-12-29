package com.sayed.samir.dalil.feature_hadith.viewmodel

import android.util.Log
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sayed.samir.dalil.domain.remote.models.hadith.Hadith
import com.sayed.samir.dalil.domain.remote.models.hadith.Hadiths
import com.sayed.samir.dalil.domain.remote.usecases.hadith.hadith_details.HadithDetailsUseCase
import com.sayed.samir.dalil.feature_hadith.viewmodel.state.HadithDetailsState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HadithDetailsViewModel @Inject constructor(
    private val hadithDetailsUseCase: HadithDetailsUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {
    private val _bookSlug = savedStateHandle.getMutableStateFlow("bookSlug", "")
    private val _chapterId = savedStateHandle.getMutableStateFlow("chapterId", 1)
    private val _chapterName = savedStateHandle.getMutableStateFlow("chapterName", "")
    val bookSlug: StateFlow<String> = _bookSlug.asStateFlow()
    val chapterName: StateFlow<String> = _chapterName.asStateFlow()
    private val _pagesNumber = MutableStateFlow<Int>(0)
    val pagesNumber: StateFlow<Int> = _pagesNumber.asStateFlow()

    //complete calling hadith details
    private val _hadithDetails = MutableStateFlow<HadithDetailsState>(HadithDetailsState.Loading)
    val hadithDetails = _hadithDetails.asStateFlow()
    private val _hadithDetailsData = MutableStateFlow<List<Hadiths>>(emptyList())
    val hadithDetailsData = _hadithDetailsData.asStateFlow()
    private val _hadithDetailsPages = MutableStateFlow<List<Int>>(emptyList())
    val hadithDetailsPages = _hadithDetailsPages.asStateFlow()

    init {
        getHadithByPage(1)
    }

    fun getHadithByPage(page: Int) {
        if (!_hadithDetailsPages.value.contains(page))
            viewModelScope.launch(Dispatchers.IO) {
                try {
                    val data = hadithDetailsUseCase.getHadithDetailsUseCase(
                        _bookSlug.value,
                        _chapterId.value.toString(), "$page"
                    )
                    _hadithDetails.value = HadithDetailsState.Success(
                        data
                    )
                    _hadithDetailsPages.value += page
                    _pagesNumber.value = data.hadiths.lastPage
                    Log.d("sayed_details_", _pagesNumber.value.toString())

                } catch (e: Exception) {
                    _hadithDetails.value = HadithDetailsState.Failed("Failed: " + e.message)
                }
            }
    }

    fun setHadithData(hadith: Hadiths) {
        _hadithDetailsData.update { it.toMutableList().apply {add(hadith)  } }
        Log.d("sayed_ha_",_hadithDetailsData.value[0].data.size.toString())

    }

    fun setPagesNumber(pages: Int) {
        _pagesNumber.value = pages
    }
}