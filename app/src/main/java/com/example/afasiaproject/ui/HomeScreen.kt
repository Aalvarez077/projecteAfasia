package com.example.afasiaproject.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.afasiaproject.ui.theme.*

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier
){
    val categories = VocabularyManager.getCategories()

    // Lista de tus colores definidos en Color.kt
    val categoryColors = listOf(
        category1Light, category2Light, category3Light, category4Light, 
        category5Light, category6Light, category7Light, category8Light, 
        category9Light, category10Light, category11Light, category12Light
    )

    val onCategoryColors = listOf(
        onCategory1Light, onCategory2Light, onCategory3Light, onCategory4Light,
        onCategory5Light, onCategory6Light, onCategory7Light, onCategory8Light,
        onCategory9Light, onCategory10Light, onCategory11Light, onCategory12Light
    )

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = modifier.padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        itemsIndexed(categories) { index, category ->
            val colorIndex = index % 12 // Esto hace que el color sea siempre del 0 al 11

            Button(
                onClick = { /* TODO: navegar a la categoría */ },
                modifier = Modifier.wrapContentWidth().fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = categoryColors[colorIndex].copy(alpha = 0.5f),
                ),
                border = BorderStroke(2.dp, categoryColors[colorIndex])

            ){
                Text(
                    text = category,
                    fontSize = 20.sp
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    HomeScreen()
}
