package com.dot.testnav3desktop

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "TestNav3Desktop",
    ) {
        App()
    }
}