package dev.rahulghag.designsystem.screenshots

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

// The library ships no general-purpose icons, so screenshots use a plain square. Icon tint comes from
// the component, so the fill colour here is irrelevant.
internal val TestIcon: ImageVector = ImageVector.Builder("TestIcon", 24.dp, 24.dp, 24f, 24f)
    .path(fill = SolidColor(Color.Black)) {
        moveTo(5f, 5f)
        lineTo(19f, 5f)
        lineTo(19f, 19f)
        lineTo(5f, 19f)
        close()
    }
    .build()
