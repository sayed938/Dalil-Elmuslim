package com.sayed.samir.dalil.azkar_feature.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.sayed.samir.dalil.data.utils.Dhikr
import com.sayed.samir.dalil.data.utils.afterPrayerAdhkar
import com.sayed.samir.dalil.data.utils.enterHomeAdhkar
import com.sayed.samir.dalil.data.utils.eveningAdhkar
import com.sayed.samir.dalil.data.utils.exitHomeAdhkar
import com.sayed.samir.dalil.data.utils.morningAdhkar
import com.sayed.samir.dalil.data.utils.sleepAdhkar
import com.sayed.samir.dalil.data.utils.wakeUpAdhkar
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class ZekrViewModel @Inject constructor(saveHandle: SavedStateHandle): ViewModel() {
    private val _zekrName= mutableStateOf("")
    val zekrName=_zekrName
    private val _zekrType: MutableStateFlow<Int> = saveHandle.getMutableStateFlow("zekrType", 1)
    private val _zekrDetails = MutableStateFlow<List<Dhikr>>(emptyList())
    val zekrDetails = _zekrDetails.asStateFlow()

    init {
        when (_zekrType.value) {
            1 -> {
                _zekrDetails.value = morningAdhkar
                _zekrName.value="اذكار الصــــباح"
            }

            2 -> {
                _zekrDetails.value = eveningAdhkar
                _zekrName.value="اذكار المســــاء"

            }

            3 -> {
                _zekrDetails.value = afterPrayerAdhkar
                _zekrName.value="اذكار بعد الــصلاة"
            }
            4 -> {
                _zekrDetails.value = sleepAdhkar
                _zekrName.value="اذكار قبل الــنوم"
            }
            5 -> {
                _zekrDetails.value = wakeUpAdhkar
                _zekrName.value="اذكار يعد الاســتيقاظ"
            }
            6 -> {
                _zekrDetails.value = enterHomeAdhkar
                _zekrName.value="اذكار دخــول المــنزل"
            }
            7 -> {
                _zekrDetails.value = exitHomeAdhkar
                _zekrName.value="اذكار الـخروج من المـــنزل"
            }
        }
    }

}
