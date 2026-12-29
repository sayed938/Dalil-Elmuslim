package com.sayed.samir.dalil.feature_moshaf.viewmodel

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.sayed.samir.dalil.data.utils.suraList
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class MoshafViewModel @Inject constructor(): ViewModel() {
    private var _suraSearchQuery = mutableStateOf("")
    var suraSearchQuery: State<String> = _suraSearchQuery
    private var _suraNum = MutableStateFlow(1)
    val suraNum = _suraNum.asStateFlow()
    private val _suraList = mutableStateOf<List<String>>(
        (1..114).mapNotNull { suraList[it] }
    )
    val filteredSuraList: State<List<Pair<Int, String>>> =
        derivedStateOf {
            _suraList.value.mapIndexedNotNull { index, name ->
                if (name.contains(_suraSearchQuery.value, ignoreCase = true)) {
                    (index + 1) to name
                } else {
                    null
                }
            }
        }

    fun updateSuraQuerySearch(sura: String) {
        _suraSearchQuery.value = sura
    }
    fun updateSuraNum(number: Int) {
        _suraNum.update { number }
    }
}