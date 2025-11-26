package com.highestaim.memecreatorcmp.core.presentation

import memecreatorcmp.composeapp.generated.resources.Res
import memecreatorcmp.composeapp.generated.resources.allDrawableResources
import org.jetbrains.compose.resources.DrawableResource

data class MemeTemplate(
    val id: String,
    val drawableResource: DrawableResource,
)

val memeTemplates = Res.allDrawableResources
    .filterKeys { it.startsWith("meme_template") }
    .map { drawableResource ->
        MemeTemplate(
            id = drawableResource.key,
            drawableResource = drawableResource.value
        )
    }

