package com.sayed.samir.dalil.feature_moshaf.viewmodel

import android.annotation.SuppressLint
import android.util.Log
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sayed.samir.dalil.data.utils.juzNames
import com.sayed.samir.dalil.domain.local.model.SuraLocalData
import com.sayed.samir.dalil.domain.local.usecase.getCustom.GetCustomSuraUseCase
import com.sayed.samir.dalil.domain.local.usecase.getMoshaf.LocalSuraUseCase
import com.sayed.samir.dalil.domain.local.usecase.insertMoshaf.InsertSuraUseCase
import com.sayed.samir.dalil.domain.remote.models.Ayahs
import com.sayed.samir.dalil.domain.remote.models.SuraTextEntity
import com.sayed.samir.dalil.domain.remote.usecases.moshaf.MoshafUseCase
import com.sayed.samir.dalil.feature_moshaf.viewmodel.states.SuraState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SuraReadingViewModel @Inject constructor(
    private val sura: MoshafUseCase,
    private val suraLocal: LocalSuraUseCase,
    private val insertSura: InsertSuraUseCase,
    private val getCustomSura: GetCustomSuraUseCase,
    saveStateHandle: SavedStateHandle
) : ViewModel() {
    private val _suraState = MutableStateFlow<SuraState>(SuraState.Idle)
    val suraState = _suraState.asStateFlow()
    private val _allSura: MutableState<List<SuraTextEntity>> = mutableStateOf(emptyList())
    val allSura: State<List<SuraTextEntity>> = _allSura
    private val _pagesCount = MutableStateFlow<Int>(1)
    val pagesCount = _pagesCount.asStateFlow()
    private val _initialPage = MutableStateFlow<Int>(1)
    val initialPage = _initialPage.asStateFlow()
    private val _suraName = MutableStateFlow("")
    val suraName = _suraName.asStateFlow()
    private val _juzName = MutableStateFlow("")
    val juzName = _juzName.asStateFlow()
    private val _hizb = MutableStateFlow(1)
    val hizb = _hizb.asStateFlow()
    private val _loadMsg = MutableStateFlow("")
    val loadMsg = _loadMsg.asStateFlow()
    private val _progressNum = MutableStateFlow(0)
    val progressNum = _progressNum.asStateFlow()
    private val _pageNumber = MutableStateFlow(0)
    val pageNumber = _pageNumber.asStateFlow()
    private val _loadFlag = MutableStateFlow(false)
    val loadFlag = _loadFlag.asStateFlow()
    private val _errorFlag = MutableStateFlow(false)
    val errorFlag = _errorFlag.asStateFlow()
    private val _suraData: MutableState<List<SuraLocalData>> =
        mutableStateOf(emptyList())
    val suraData: State<List<SuraLocalData>> = _suraData
    private val _suraText: MutableState<List<SuraLocalData>> = mutableStateOf(emptyList())
    val suraText: State<List<SuraLocalData>> = _suraText
    val suraNumber: MutableStateFlow<Int> =
        saveStateHandle.getMutableStateFlow("suraReadNum", 1)

    init {
        viewModelScope.launch {
            getSuraText(suraNumber.value)
            _pageNumber.update {
                getCustomSura.getCustomSuraUseCase(suraNumber.value).first().pageNumber
            }
        }

    }

    fun updateSuraName(name: String) {
        _suraName.update { name }
    }

    fun updateJuzName(juz: Int) {
        _juzName.update { juzNames[juz]!! }
    }

    fun updateHizb(hizb: Int) {
        _hizb.update { hizb }
    }

    fun updateLoadMsg(msg: String) {
        _loadMsg.update { msg }
    }

    fun updateLoadFlag(flag: Boolean) {
        _loadFlag.update { flag }
    }

    fun updateErrorFlag(flag: Boolean) {
        _errorFlag.update { flag }
    }

    fun getSuraPage() {
        viewModelScope.launch(Dispatchers.IO) {

        }
    }

    @SuppressLint("SuspiciousIndentation")
    fun updateSuraData(data: List<SuraLocalData>) {
        Log.d("sayed_oppp", "RR1 " + data.size)

        _suraData.value = data
        _initialPage.update { data.first().pageNumber }
        _pagesCount.update { (data.last().pageNumber - data.first().pageNumber) + 1 }
        _suraName.update { data.first().suraName }
        _juzName.update { juzNames[data.first().juza]!! }
        _hizb.update { data.first().hizbQuarter }
        _suraText.value = data
        Log.d("sayed_oppp", "RR2 " + _suraText.value.size)

    }

    suspend fun getSuraText(suraNumber: Int) {
        _suraState.value = SuraState.Loading("تحميل...")
        if (suraLocal.getLocalSuraUseCase().isEmpty()) {
            val job = viewModelScope.launch(Dispatchers.IO) {
                try {
                    for (i in 1..114) {
                        val result = sura.getSuraTextUseCase(i)
                        val name = result.name
                        val englishName = result.englishName
                        val revType = result.revelationType
                        val num = result.numberOfAyahs
                        val suraNumber = result.number
                        result.ayahs.forEach {
                            insertSura.insertSuraUseCase(
                                SuraLocalData(
                                    it.number,
                                    if (it.numberInSurah == result.numberOfAyahs && suraNumber != 114)
                                        it.text.replace("\r\n", "\n")
                                            .replace("\n", " ").trim() + "\n"
                                    else if (it.numberInSurah != 1 || suraNumber == 9)
                                        it.text.replace(
                                            "\n",
                                            ""
                                        ).replace("\r", "").trim()
                                    else {
                                        it.text.replace("\r\n", "\n")
                                            .replace("\n", " ")
                                            .replace(
                                                "بِسۡمِ ٱللَّهِ ٱلرَّحۡمَـٰنِ ٱلرَّحِیمِ ",
                                                "\n"+"بِسۡمِ ٱللَّهِ ٱلرَّحۡمَـٰنِ ٱلرَّحِیمِ\n"
                                            )
                                            .trim()

                                    },
                                    it.numberInSurah,
                                    it.page,
                                    if (it.sajda.isJsonObject) true else false,
                                    it.hizbQuarter,
                                    name,
                                    englishName,
                                    revType,
                                    num,
                                    it.juz, suraNumber
                                )
                            )
                        }
                        _progressNum.update { i }
                    }
                } catch (e: Exception) {
                    _suraState.value = SuraState.Failure("خطأ في التنزيل: ${e.message} ")
                }
            }
            job.join()
            if (job.isCompleted) {
                viewModelScope.launch(Dispatchers.IO) {
                    try {
                        _suraState.value =
                            SuraState.Success(getCustomSura.getCustomSuraUseCase(suraNumber))
                    } catch (e: Exception) {
                        _suraState.value = SuraState.Failure("خطأ في التخزين المحلي: ${e.message} ")
                    }
                }
            }
        } else {
            viewModelScope.launch(Dispatchers.IO) {
                try {
                    _suraState.value =
                        SuraState.Success(suraLocal.getLocalSuraUseCase())
                } catch (e: Exception) {
                    _suraState.value = SuraState.Failure("خطأ: ${e.message}")
                }
            }
        }

    }
}