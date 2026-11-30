package com.example.afasiaproject

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.rememberNavController
import com.example.afasiaproject.navegation.AppNavegation
import com.example.afasiaproject.ui.ElevatedWordPhrase
import com.example.afasiaproject.ui.HorizontalDivider
import com.example.afasiaproject.ui.PhraseViewModel
import com.example.afasiaproject.ui.VocabularyManager
import com.example.afasiaproject.ui.clearPhrase
import com.example.afasiaproject.ui.theme.AfasiaProjectTheme

@Composable
fun AfasiaApp() {
    val navController = rememberNavController()
    
    Scaffold(
        topBar = {
            AfasiaTopBar()
        }
    ) { innerPadding ->
        AppNavegation(
            navController = navController,
            modifier = Modifier.padding(innerPadding)
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AfasiaTopBar(

    ) {
    Column (
        modifier = Modifier.padding(horizontal = 32.dp)


    ){
        TopAppBar(
            title = {
                Text(
                    text = "Afasia Project"
                )
            }
        )
        HorizontalDivider()

        ActualPhrase()

        HorizontalDivider()
    }
}

@Composable
fun ActualPhrase(
    modifier: Modifier = Modifier
) {
    Row(modifier.fillMaxWidth(1f)) {
        Text(
        text = "Frase Actual:",
        modifier = modifier.padding(vertical = 8.dp)
    )
        Button(onClick = { clearPhrase() }) {
            Icon(
                imageVector = Icons.Default.Delete,
                contentDescription = "Eliminar",
                tint = Color(0xFFE6E1E5)
            )
        }
    }

    PhraseViewModel()
}

@Preview(showBackground = true)
@Composable
fun AfasiaAppPreview() {
    AfasiaProjectTheme {
        AfasiaApp()
    }
}
