package com.ganggym.bamagang.workout.ui

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

// Ті самі заокруглення, що в Figma (колекція Radius) — гостріші за стандартні M3.
// Компоненти беруть їх самі: Card → medium, TextField/меню → extraSmall, чіпи → small, діалоги → extraLarge.
// Кнопки — ні: у них за замовчуванням пігулка, форму треба передавати явно.

internal val GangGymShapes = Shapes(
    extraSmall = RoundedCornerShape(2.dp),
    small = RoundedCornerShape(4.dp),
    medium = RoundedCornerShape(6.dp),
    large = RoundedCornerShape(8.dp),
    extraLarge = RoundedCornerShape(12.dp),
)
