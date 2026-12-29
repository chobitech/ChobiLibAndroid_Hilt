package com.chobitech.lib.android.composable

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import com.chobitech.lib.android.fireswitch.FireSwitch

@Composable
fun rememberFireSwitch(
): FireSwitch {
    return remember { FireSwitch() }
}

@Composable
fun rememberFireSwitch(
    onFired: (suspend () -> Unit)
): FireSwitch {
    val fsw = rememberFireSwitch()

    val onFiredState by rememberUpdatedState(onFired)

    fsw.OnFired {
        onFiredState()
    }

    return fsw
}
