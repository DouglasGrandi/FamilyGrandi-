package com.familygrandi.karaoke.data.drive

import com.familygrandi.karaoke.model.Song
import com.familygrandi.karaoke.model.SongList

class DriveRepository(private val api: DriveApi) {
  suspend fun loadSongsFromIndex(indexUrl: String): List<Song> {
    val r = api.fetchIndex(indexUrl)
    if (r.isSuccessful) return r.body()?.songs.orEmpty()
    else error("Falha ao carregar index.json: ${r.code()}")
  }

  suspend fun loadSongsFromFolder(folderId: String, apiKey: String): List<Song> {
    val q = "'$folderId' in parents and trashed=false"
    val res = api.listFiles(query = q, apiKey = apiKey)
    return res.files
      .filter { it.mimeType.startsWith("video/") || it.mimeType.startsWith("audio/") }
      .map {
        Song(
          id = it.id,
          title = it.name.substringBeforeLast('.'),
          artist = null,
          url = "https://drive.google.com/uc?export=download&id=${it.id}",
          durationMs = null
        )
      }
  }
}
