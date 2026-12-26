package com.chobitech.lib.android.backhandler

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class ChobiBackHandlerViewModel @Inject constructor(
    private val chobiBackHandlerState: ChobiBackHandlerState
) : ViewModel() {

    val lastBackPressedTimeMsFlow = chobiBackHandlerState.lastBackPressedTimeMsFlow

    fun setLastBackPressedTimeMs(ms: Long) =
        chobiBackHandlerState.setLastBackPressedTimeMs(ms)

}