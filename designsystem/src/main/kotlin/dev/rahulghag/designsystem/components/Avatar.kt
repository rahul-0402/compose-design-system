package dev.rahulghag.designsystem.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.rahulghag.designsystem.theme.AppTheme

enum class AvatarSize(internal val size: Dp) {
    Small(24.dp),
    Medium(40.dp),
    Large(56.dp),
}

/**
 * A round avatar. Shows [image] when given, otherwise the person's initials on a colour derived
 * from [name]. The design system doesn't load images: pass a painter from Coil or similar, and
 * pass `null` while it loads or if it fails so the initials show instead of an empty circle.
 *
 * TalkBack reads [contentDescription], the name by default. Pass `null` when the name is already
 * shown next to the avatar, such as in a [DsListItem], so it isn't read twice.
 */
@Composable
fun DsAvatar(
    name: String,
    modifier: Modifier = Modifier,
    size: AvatarSize = AvatarSize.Medium,
    image: Painter? = null,
    contentDescription: String? = name,
) {
    val colors = AppTheme.colors
    val palette = listOf(
        colors.primaryContainer to colors.onPrimaryContainer,
        colors.secondaryContainer to colors.onSecondaryContainer,
        colors.surfaceVariant to colors.onSurfaceVariant,
    )
    val (background, content) = remember(name, palette) { palette[avatarColorIndex(name, palette.size)] }
    val base = modifier
        .size(size.size)
        .clip(AppTheme.shapes.full)
        .then(
            if (contentDescription !=
                null
            ) {
                Modifier.semantics { this.contentDescription = contentDescription }
            } else {
                Modifier
            },
        )

    if (image != null) {
        Image(painter = image, contentDescription = null, modifier = base, contentScale = ContentScale.Crop)
    } else {
        Box(modifier = base.background(background), contentAlignment = Alignment.Center) {
            Text(text = initials(name), style = initialsStyle(size), color = content)
        }
    }
}

@Composable
private fun initialsStyle(size: AvatarSize): TextStyle = when (size) {
    AvatarSize.Small -> AppTheme.typography.labelSmall
    AvatarSize.Medium -> AppTheme.typography.labelLarge
    AvatarSize.Large -> AppTheme.typography.titleMedium
}
