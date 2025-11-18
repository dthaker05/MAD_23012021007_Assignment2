package com.example.mad_23012021007_assignment2.ui1


import androidx.compose.foundation.layout.*
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mad_23012021007_assignment2.network.ApiService
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TestScreen(bookName: String) {
    val scope = rememberCoroutineScope()
    var question by remember { mutableStateOf<String?>(null) }
    var loading by remember { mutableStateOf(true) }

    LaunchedEffect(bookName) {
        scope.launch {
            loading = true
            val result = ApiService.getQuestion(bookName, "medium")
            question = result
            loading = false
        }
    }

    Scaffold(topBar = { TopAppBar(title = { Text("Test") }) }) { inner ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(inner)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Selected Book: $bookName")
            Spacer(modifier = Modifier.height(16.dp))
            if (loading) {
                CircularProgressIndicator()
            } else {
                Text(question ?: "No question available", modifier = Modifier.fillMaxWidth())
            }
        }
    }
}
