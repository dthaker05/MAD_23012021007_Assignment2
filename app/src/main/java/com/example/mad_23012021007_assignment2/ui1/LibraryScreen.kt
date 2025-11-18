package com.example.mad_23012021007_assignment2.ui1


import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LibraryScreen(onBookSelected: (String) -> Unit) {
    val books = listOf("Physics Fundamentals", "Biology Basics", "World History")
    Scaffold(
        topBar = { TopAppBar(title = { Text("Library") }) }
    ) { inner ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(inner)
                .padding(12.dp)
        ) {
            items(books) { book ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                        .clickable { onBookSelected(book) }
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(book)
                    }
                }
            }
        }
    }
}
