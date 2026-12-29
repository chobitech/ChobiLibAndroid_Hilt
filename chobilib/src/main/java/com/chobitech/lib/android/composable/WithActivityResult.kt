package com.chobitech.lib.android.composable

import android.content.Context
import androidx.activity.result.contract.ActivityResultContract
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import com.chobitech.lib.android.fireswitch.FireSwitch


@Composable
fun <I, O> WithActivityResult(
    argsGetter: () -> I,
    contractGenerator: () -> ActivityResultContract<I, O>,
    fireSwitch: FireSwitch = rememberFireSwitch(),
    onResult: (context: Context, result: O) -> Unit
) {
    val currentLauncher = rememberActivityResultLauncher(
        contractGenerator = contractGenerator,
        onResult = onResult
    )

    val currentArgsGetter by rememberUpdatedState(argsGetter)

    fireSwitch.OnFired {
        currentLauncher.launch(currentArgsGetter())
    }
}


//
//import android.content.Context
//import androidx.activity.result.contract.ActivityResultContract
//import androidx.compose.runtime.Composable
//import com.chobitech.lib.android.fireswitch.FireSwitch
//
//
//@Composable
//fun <I, O> WithActivityResult(
//    fireSwitch: FireSwitch = rememberFireSwitch(),
//    argsGetter: () -> I,
//    contractGenerator: () -> ActivityResultContract<I, O>,
//    onResult: (context: Context, result: O) -> Unit,
//    content: @Composable (fireSwitch: FireSwitch) -> Unit
//) {
//    val fireSwitch = rememberActivityResultLauncherFireSwitch(
//        argsGetter = argsGetter,
//        contractGenerator = contractGenerator,
//        onResult = onResult
//    )
//
//    content(fireSwitch)
//}
