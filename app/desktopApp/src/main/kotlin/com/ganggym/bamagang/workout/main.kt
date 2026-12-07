package com.ganggym.bamagang.workout

import androidx.compose.ui.graphics.painter.BitmapPainter
import androidx.compose.ui.graphics.toComposeImageBitmap
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.ganggym.bamagang.workout.di.initKoin
import org.jetbrains.skia.Image

fun main() {
    initKoin()
    // Іконка вікна й панелі задач. Лежить у src/main/resources, бо Res зі :app:shared — internal.
    val appIcon = BitmapPainter(
        Image.makeFromEncoded(
            requireNotNull(Thread.currentThread().contextClassLoader.getResourceAsStream("app_icon.png")) {
                "app_icon.png is missing from desktopApp resources"
            }.use { it.readBytes() }
        ).toComposeImageBitmap()
    )
    application {
        Window(
            onCloseRequest = ::exitApplication,
            title = "GangGym",
            icon = appIcon,
        ) {
            App()
        }
    }
}
