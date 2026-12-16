package mephi.practice.todolist.presentation.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val scheme = lightColorScheme(
    primary = Primary, primaryContainer = PrimaryContainer, onPrimaryContainer = OnPrimaryContainer,
    secondary = Secondary, tertiary = Tertiary, background = Surface, surface = Surface,
    onSurface = OnSurface, onBackground = OnSurface
)

@Composable
fun TodoTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = scheme, typography = TodoTypography, shapes = TodoShapes, content = content)
}
