package com.highestaim.memecreatorcmp

import androidx.compose.runtime.*
import com.highestaim.memecreatorcmp.core.theme.MemeCreatorTheme
import com.highestaim.memecreatorcmp.meme_gallery.MemeGalleryScreen
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    MemeCreatorTheme {
        MemeGalleryScreen {
        }
    }
}