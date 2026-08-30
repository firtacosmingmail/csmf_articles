package ro.csmf.blog.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import ro.csmf.blog.tokens.DesignColors
import ro.csmf.blog.tokens.DesignTypography

private val TokenColors = lightColorScheme(
    primary = DesignColors.primary,
    onPrimary = DesignColors.onPrimary,
    background = DesignColors.background,
    surface = DesignColors.surface,
    onSurface = DesignColors.onSurface,
    onSurfaceVariant = DesignColors.onSurfaceVariant
)

private val TokenTypography = Typography(
    titleLarge = DesignTypography.titleLarge,
    bodyLarge = DesignTypography.bodyLarge,
    labelSmall = DesignTypography.labelSmall
)

@Composable
fun CsmfArticlesTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = TokenColors,
        typography = TokenTypography,
        content = content
    )
}
