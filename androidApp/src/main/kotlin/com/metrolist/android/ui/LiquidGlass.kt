package com.metrolist.android.ui

import android.os.Build
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.kyant.backdrop.backdrops.layerBackdrop
import com.kyant.backdrop.backdrops.rememberLayerBackdrop
import com.kyant.backdrop.drawBackdrop
import com.kyant.backdrop.effects.blur
import com.kyant.backdrop.effects.lens
import com.kyant.backdrop.effects.vibrancy
import com.metrolist.shared.settings.Settings
import com.metrolist.shared.ui.navigation.GlassEffect

/** Blur needs Android 12; the edge bending also needs Android 13. */
@Composable
internal fun rememberLiquidGlass(): GlassEffect? {
    val background = MaterialTheme.colorScheme.surface
    val backdrop =
        rememberLayerBackdrop {
            drawRect(background)
            drawContent()
        }
    val enabled = Settings.shared.liquidGlass
    return remember(backdrop, enabled) {
            if (!enabled || Build.VERSION.SDK_INT < Build.VERSION_CODES.S) {
                null
            } else {
                GlassEffect(
                    source = Modifier.layerBackdrop(backdrop),
                    panel = { shape, tint ->
                        Modifier.drawBackdrop(
                            backdrop = backdrop,
                            shape = { shape },
                            effects = {
                                vibrancy()
                                blur(3.dp.toPx())
                                lens(16.dp.toPx(), 32.dp.toPx())
                            },
                            onDrawSurface = {
                                // Read while drawing, so the slider updates the glass at once. 0.35 is the callers' normal tint.
                                val opacity = 1f - Settings.shared.liquidGlassTransparency / 100f
                                drawRect(tint.copy(alpha = (opacity + tint.alpha - 0.35f).coerceIn(0f, 1f)))
                            },
                        )
                    },
                )
            }
        }
}
