package com.example.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat

private val LightBlueWhiteScheme = lightColorScheme(
    primary = PrimaryBlue,
    onPrimary = PureWhite,
    primaryContainer = SkyContainer,
    onPrimaryContainer = RoyalBlue,
    secondary = BrightBlue,
    onSecondary = PureWhite,
    secondaryContainer = IceBlueContainer,
    onSecondaryContainer = PrimaryBlue,
    tertiary = RoyalBlue,
    onTertiary = PureWhite,
    tertiaryContainer = SkyContainer,
    onTertiaryContainer = RoyalBlue,
    background = IceBackground,
    onBackground = DeepSlate,
    surface = PureWhite,
    onSurface = DeepSlate,
    surfaceVariant = SurfaceTintBlue,
    onSurfaceVariant = MutedSlate,
    outline = SoftBlueOutline,
    outlineVariant = SubtleDividerBlue,
    error = UrgentRose,
    onError = PureWhite,
    errorContainer = UrgentRoseBg,
    onErrorContainer = UrgentRose
)

private val DarkBlueScheme = darkColorScheme(
    primary = DarkPrimaryBlue,
    onPrimary = Color(0xFF003258),
    primaryContainer = DarkPrimaryContainer,
    onPrimaryContainer = Color(0xFFD1E4FF),
    secondary = SkyBlueAccent,
    onSecondary = Color(0xFF003549),
    secondaryContainer = Color(0xFF19324D),
    onSecondaryContainer = Color(0xFFBAE6FD),
    tertiary = DarkPrimaryBlue,
    onTertiary = Color(0xFF003258),
    background = DarkBackground,
    onBackground = DarkOnSurface,
    surface = DarkSurface,
    onSurface = DarkOnSurface,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkMutedText,
    outline = Color(0xFF2D4363),
    outlineVariant = Color(0xFF1E2D45),
    error = Color(0xFFFCA5A5),
    onError = Color(0xFF7F1D1D)
)

val SchoolShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun AtmanandSchoolTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkBlueScheme else LightBlueWhiteScheme
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
            }
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        shapes = SchoolShapes,
        content = content
    )
}
