package com.example.historia_jazz

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.unit.dp
import com.example.historia_jazz.ui.theme.Historia_jazzTheme
import com.example.historia_jazz.data.model.Book
import com.example.historia_jazz.data.repository.BooksRepository
import coil.compose.AsyncImage

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Historia_jazzTheme {
                BooksScreen()
            }
        }
    }
}

@Composable
fun BooksScreen(modifier: Modifier = Modifier) {
    val repo = remember { BooksRepository() }

    var books by remember { mutableStateOf<List<Book>>(emptyList()) }
    var loading by remember { mutableStateOf(true) }
    var error by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(Unit) {
        loading = true
        error = null
        try {
            books = repo.searchBooks("punk history")
        } catch (e: Exception) {
            error = e.message ?: "Error desconocido"
        } finally {
            loading = false
        }
    }

    Column(modifier = modifier.padding(16.dp)) {
        Text(text = "Google Books")
        Spacer(modifier = Modifier.height(12.dp))

        when {
            loading -> {
                Box(modifier = Modifier.padding(8.dp)) {
                    CircularProgressIndicator()
                }
            }

            error != null -> {
                Text(text = "Error: $error")
            }

            else -> {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(books) { book ->
                        BookRow(book = book)
                    }
                }
            }
        }
    }
}

@Composable
private fun BookRow(book: Book) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        val url = book.thumbnailUrl
        AsyncImage(
            model = url,
            contentDescription = book.title,
            modifier = Modifier
                .size(64.dp)
                .clip(RoundedCornerShape(8.dp)),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.size(12.dp))

        Text(text = book.title)
}
}