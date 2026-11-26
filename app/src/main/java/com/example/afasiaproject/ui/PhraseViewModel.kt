package com.example.afasiaproject.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ContextualFlowRow
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// Esta lista simula las palabras que el usuario ha ido eligiendo
val phrase = listOf("Hola", "quiero", "comer", "una", "manzana", "muy", "grande", "y", "roja")

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PhraseViewModel(
    modifier: Modifier = Modifier
) {
    FlowRow(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        phrase.forEach { word ->
            ElevatedWordPhrase(word)
        }
    }
}

@Preview
@Composable
fun PhraseViewModelPreview() {
    PhraseViewModel()
}