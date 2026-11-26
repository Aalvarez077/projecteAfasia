package com.example.afasiaproject.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.afasiaproject.ui.theme.getCategoryColor

@Composable
fun CategoryScreen(categoryName: String, navController: NavHostController, subCategory: String? =null, modifier: Modifier = Modifier ) {

    val items: List<String> = if (subCategory != null) {
        VocabularyManager.getWords(categoryName, subCategory)
    }else if (VocabularyManager.hasSubcategories(categoryName)) {
        VocabularyManager.getSubcategories(categoryName)
    }else {
        VocabularyManager.getWords(categoryName)

    }
    val color = getCategoryColor(categoryName)
    val showingSubcategories = subCategory == null &&
            VocabularyManager.hasSubcategories(categoryName)
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = modifier.padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(items) { item ->


            Button(
                onClick = {// TODO:
                },
                modifier = Modifier
                    .wrapContentWidth()
                    .fillMaxWidth()
                    .height(100.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = color.copy(alpha = 0.5f),
                ),
                border = BorderStroke(2.dp, color),
                shape = RoundedCornerShape(20.dp)

            ){
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = item,
                        fontSize = 20.sp,
                        style = LocalTextStyle.current.copy(
                            drawStyle = Stroke(
                                miter = 10f,
                                width = 10f,
                                join = StrokeJoin.Round
                            ),
                            color = color
                        ),
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = item,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.surface
                    )
                }
            }
        }
    }

}