package com.highestaim.memecreatorcmp.meme_editor.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.highestaim.memecreatorcmp.core.presentation.MemeTemplate
import com.highestaim.memecreatorcmp.core.theme.MemeCreatorTheme
import memecreatorcmp.composeapp.generated.resources.Res
import memecreatorcmp.composeapp.generated.resources.meme_template_01
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun MemeEditorRoot(
    template: MemeTemplate,
    onGoBack: () -> Unit,
    viewModel: MemeEditorViewModel = koinViewModel()
) {
    val state: State<MemeEditorState> = viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(state.value.hasLeftEditor) {
        if(state.value.hasLeftEditor) {
            onGoBack()
        }
    }

    MemeEditorScreen(
        template = template,
        onAction = viewModel::onAction,
        state = state.value
    )
}

@Composable
fun MemeEditorScreen(
    template: MemeTemplate,
    state: MemeEditorState,
    onAction: (MemeEditorAction) -> Unit,
) {

}

@Preview
@Composable
private fun Preview() {
    MemeCreatorTheme {
        MemeEditorScreen(
            template = MemeTemplate(
                id = "meme_template_01",
                drawableResource = Res.drawable.meme_template_01
            ),
            state = MemeEditorState(),
            onAction = {}
        )
    }
}