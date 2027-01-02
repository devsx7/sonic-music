package com.metrolist.android.ui

import android.os.Build
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.kyant.backdrop.backdrops.layerBackdrop
import com.kyant.backdrop.backdrops.rememberLayerBackdrop
import com.kyant.backdrop.drawBackdrop
import com.kyant.backdrop.effects.blur
import com.kyant.backdrop.effects.lens
import com.kyant.backdrop.effects.vibrancy
import com.metrolist.shared.ui.navigation.GlassEffect
import com.metrolist.shared.ui.navigation.LocalGlassEffect

/** Blur needs Android 12; the edge bending also needs Android 13. */
@Composable
internal fun ProvideLiquidGlass(content: @Composable () -> Unit) {
    val background = MaterialTheme.colorScheme.surface
    val backdrop =
        rememberLayerBackdrop {
            drawRect(background)
            drawContent()
        }
    val glass =
        remember(backdrop) {
            if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S) {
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
                            onDrawSurface = { drawRect(tint) },
                        )
                    },
                )
            }
        }
    CompositionLocalProvider(LocalGlassEffect provides glass, content = content)
}
