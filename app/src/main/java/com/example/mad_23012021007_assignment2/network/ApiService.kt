package com.example.mad_23012021007_assignment2.network


import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.net.HttpURLConnection
import java.net.URLEncoder
import java.net.URL
import kotlin.text.Charsets.UTF_8

object ApiService {
    // If testing on emulator and your backend runs on localhost:5000, use 10.0.2.2
    private const val BASE_URL = "http://10.0.2.2:5000"

    suspend fun getQuestion(book: String, level: String): String {
        return withContext(Dispatchers.IO) {
            try {
                val encodedBook = URLEncoder.encode(book, UTF_8.name())
                val encodedLevel = URLEncoder.encode(level, UTF_8.name())
                val url = URL("$BASE_URL/generate?book=$encodedBook&level=$encodedLevel")
                val conn = url.openConnection() as HttpURLConnection
                conn.requestMethod = "GET"
                conn.connectTimeout = 8000
                conn.readTimeout = 8000
                conn.inputStream.bufferedReader().use { it.readText() }
            } catch (e: Exception) {
                "Error generating question: ${e.localizedMessage ?: e.message}"
            }
        }
    }
}
