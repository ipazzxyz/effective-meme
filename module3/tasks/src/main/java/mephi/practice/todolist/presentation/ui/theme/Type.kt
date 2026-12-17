package mephi.practice.todolist.presentation.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import mephi.practice.todolist.R

private val manrope = FontFamily(Font(R.font.manrope))
private val defaults = Typography()
val TodoTypography = Typography(
    headlineMedium = defaults.headlineMedium.copy(fontFamily = manrope),
    titleLarge = defaults.titleLarge.copy(fontFamily = manrope),
    titleMedium = defaults.titleMedium.copy(fontFamily = manrope),
    bodyLarge = defaults.bodyLarge.copy(fontFamily = manrope),
    bodyMedium = defaults.bodyMedium.copy(fontFamily = manrope),
    labelLarge = defaults.labelLarge.copy(fontFamily = manrope)
)
