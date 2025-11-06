package com.familygrandi.karaoke.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.familygrandi.karaoke.domain.QueueManager
import com.familygrandi.karaoke.model.Song

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    setContent {
      MaterialTheme {
        val queueManager = remember { QueueManager() }
        var songs by remember { mutableStateOf(sampleSongs()) }
        var current by remember { mutableStateOf<Song?>(null) }

        Surface(Modifier.fillMaxSize()) {
          Column(Modifier.fillMaxSize().padding(24.dp)) {
            Text("FamilyGrandi", style = MaterialTheme.typography.headlineMedium)
            Spacer(Modifier.height(12.dp))
            LazyColumn(Modifier.weight(1f)) {
              items(songs) { s ->
                SongRow(
                  song = s,
                  onPlay = { current = s; queueManager.add(s) },
                  onQueue = { queueManager.add(s) }
                )
              }
            }
            Spacer(Modifier.height(8.dp))
            Text("Na fila: ${'$'}{queueManager.queue.collectAsState().value.size}")
            current?.let { Text("Tocando: ${'$'}{it.title}") }
          }
        }
      }
    }
  }
}

@Composable
fun SongRow(song: Song, onPlay: () -> Unit, onQueue: () -> Unit) {
  ElevatedCard(Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
    Row(Modifier.fillMaxWidth().padding(12.dp)) {
      Column(Modifier.weight(1f)) {
        Text(song.title, style = MaterialTheme.typography.titleMedium)
        song.artist?.let { Text(it, style = MaterialTheme.typography.bodyMedium) }
      }
      Spacer(Modifier.width(8.dp))
      Button(onClick = onQueue) { Text("Fila") }
      Spacer(Modifier.width(8.dp))
      Button(onClick = onPlay) { Text("Tocar") }
    }
  }
}

fun sampleSongs(): List<Song> = listOf(
  Song(id = "demo1", title = "Evidências", artist = "Chitãozinho & Xororó",
    url = "https://example.com/demo1.mp4", durationMs = null),
  Song(id = "demo2", title = "Tempo Perdido", artist = "Legião Urbana",
    url = "https://example.com/demo2.mp4", durationMs = null)
)
