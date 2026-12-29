package com.chobitech.lib.android.composable

import android.content.Context
import androidx.activity.result.contract.ActivityResultContract
import androidx.compose.runtime.Composable
import com.chobitech.lib.android.fireswitch.FireSwitch

@Composable
fun <I, O> rememberActivityResultFireSwitch(
    argsGetter: () -> I,
    contractGenerator: () -> ActivityResultContract<I, O>,
    onResult: (context: Context, result: O) -> Unit
): FireSwitch {

    val sw = rememberFireSwitch()

    WithActivityResult(
        argsGetter = argsGetter,
        contractGenerator = contractGenerator,
        fireSwitch = sw,
        onResult = onResult,
    )

    return sw
}
