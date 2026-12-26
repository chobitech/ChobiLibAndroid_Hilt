package com.chobitech.lib.android.backhandler

import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.activity.compose.LocalActivity
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.chobitech.lib.android.R
import kotlinx.coroutines.launch


@Composable
fun ChobiBackHandler(
    enabled: Boolean = true,
    exitTimeoutMs: Long = 2000,
    onShowMessage: (suspend (message: String) -> Unit)? = null,
    onBackPressedWhenDisabled: (suspend () -> Unit)? = null,
) {
    val scope = rememberCoroutineScope()
    val context = LocalContext.current
    val appCon = context.applicationContext

    val chobiBackHandlerViewModel: ChobiBackHandlerViewModel = hiltViewModel()
    val activity = LocalActivity.current


    BackHandler {
        if (enabled) {
            val waitMs = System.currentTimeMillis() - chobiBackHandlerViewModel.lastBackPressedTimeMsFlow.value
            when (waitMs < exitTimeoutMs) {
                true -> activity?.finish()
                false -> {
                    chobiBackHandlerViewModel.setLastBackPressedTimeMs(System.currentTimeMillis())
                    onShowMessage?.apply {
                        scope.launch {
                            invoke(appCon.getString(R.string.msg_press_back_to_exit))
                        }
                    } ?: run {
                        Toast.makeText(appCon, R.string.msg_press_back_to_exit, Toast.LENGTH_SHORT)
                            .show()
                    }
                }
            }
        } else {
            scope.launch {
                onBackPressedWhenDisabled?.invoke()
            }
        }
    }

}