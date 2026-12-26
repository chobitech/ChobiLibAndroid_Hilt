package com.chobitech.lib.android.backhandler

import dagger.hilt.android.scopes.ViewModelScoped
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@ViewModelScoped
class ChobiBackHandlerState @Inject constructor(

) {
    private val lastBackPressedTimeMs = MutableStateFlow<Long>(0)
    val lastBackPressedTimeMsFlow = lastBackPressedTimeMs.asStateFlow()

    fun setLastBackPressedTimeMs(ms: Long) {
        lastBackPressedTimeMs.value = ms
    }



}