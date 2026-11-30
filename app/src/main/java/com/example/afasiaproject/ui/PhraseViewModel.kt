package com.example.afasiaproject.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp


val phrase = mutableStateListOf<String>()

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

fun clearPhrase(){
    phrase.clear()
}
@Preview(showBackground = true)
@Composable
fun PhraseViewModelPreview() {
    PhraseViewModel()
}
