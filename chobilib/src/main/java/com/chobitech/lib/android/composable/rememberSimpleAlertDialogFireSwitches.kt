package com.chobitech.lib.android.composable

import androidx.compose.material3.AlertDialog
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.chobitech.lib.android.fireswitch.FireSwitch


data class AlertDialogFireSwitch(
    val openSwitch: FireSwitch,
    val closeSwitch: FireSwitch,
)


@Composable
fun rememberSimpleAlertDialogFireSwitches(
    allowCloseOnTapOutside: Boolean = true,
    title: @Composable (() -> Unit)? = null,
    dialogContent: @Composable (closeSwitch: FireSwitch) -> Unit,
    confirmButton: @Composable (closeSwitch: FireSwitch) -> Unit,
    dismissButton: @Composable ((closeSwitch: FireSwitch) -> Unit)? = null,
): AlertDialogFireSwitch {

    var showDialog by remember { mutableStateOf(false) }


    val openSw = rememberFireSwitch {
        showDialog = true
    }

    val closeSw = rememberFireSwitch {
        showDialog = false
    }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = {
                if (allowCloseOnTapOutside) {
                    showDialog = false
                }
            },
            title = title,
            text = {
                dialogContent(closeSw)
            },
            confirmButton = {
                confirmButton(closeSw)
            },
            dismissButton = dismissButton?.let {
                {
                    it(closeSw)
                }
            }
        )
    }

    return remember {
        AlertDialogFireSwitch(openSw, closeSw)
    }
}