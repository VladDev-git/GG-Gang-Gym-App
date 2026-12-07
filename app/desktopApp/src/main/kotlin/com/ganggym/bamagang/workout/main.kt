package com.ganggym.bamagang.workout

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.ganggym.bamagang.workout.di.initKoin
import java.awt.image.BufferedImage
import javax.imageio.ImageIO

fun main() {
    initKoin()
    val appIcons = loadAppIcons()
    application {
        Window(
            onCloseRequest = ::exitApplication,
            title = "GangGym",
        ) {
            // Кілька готових розмірів: система бере точний (16 — заголовок, 24–48 — панель задач),
            // а не зменшує одну велику картинку, від чого дрібна іконка стає кашею.
            LaunchedEffect(Unit) { window.iconImages = appIcons }
            App()
        }
    }
}

private fun loadAppIcons(): List<BufferedImage> =
    listOf(16, 20, 24, 32, 40, 48, 64, 128, 256).map { size ->
        val path = "icons/app_icon_$size.png"
        val stream = requireNotNull(Thread.currentThread().contextClassLoader.getResourceAsStream(path)) {
            "$path is missing from desktopApp resources"
        }
        stream.use { ImageIO.read(it) }
    }
