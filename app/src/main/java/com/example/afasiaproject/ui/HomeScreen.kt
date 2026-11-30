package com.example.afasiaproject.ui

import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier


@Composable
fun HomeScreen(
    modifier: Modifier = Modifier
){

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = modifier
    ) {
        items (VocabularyManager.getCategories() ) {
                category ->
            Button(onClick = { // TODO: navigate to category
            //
                },
                modifier = Modifier.wrapContentWidth()
            ){
                Text(category)
            }
        }
    }
}
