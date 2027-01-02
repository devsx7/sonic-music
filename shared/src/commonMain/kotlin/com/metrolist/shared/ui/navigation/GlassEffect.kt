package com.metrolist.shared.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape

/** Glass drawing supplied by the platform. Null keeps the normal solid look. */
class GlassEffect(
    val source: Modifier,
    val panel: (shape: Shape, tint: Color) -> Modifier,
)

val LocalGlassEffect = staticCompositionLocalOf<GlassEffect?> { null }
