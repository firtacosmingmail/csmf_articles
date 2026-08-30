package ro.csmf.blog

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import ro.csmf.blog.tokens.DesignSpacing

@Composable
fun TokenShowcaseScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(DesignSpacing.large),
        verticalArrangement = Arrangement.spacedBy(DesignSpacing.medium)
    ) {
        Text(
            text = "Styled from figma-tokens.json",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = "Every color, spacing value, and text style on this screen came from the same JSON file a Figma tokens plugin would export.",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface
        )
        Column(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.surface)
                .padding(DesignSpacing.medium)
        ) {
            Text(
                text = "primary",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Column(
                modifier = Modifier
                    .background(MaterialTheme.colorScheme.primary)
                    .padding(DesignSpacing.small)
            ) {
                Text(
                    text = "#B8613F",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onPrimary
                )
            }
        }
    }
}
