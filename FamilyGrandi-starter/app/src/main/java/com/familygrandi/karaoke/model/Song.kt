package com.familygrandi.karaoke.model

data class Song(
  val id: String,
  val title: String,
  val artist: String?,
  val url: String,
  val durationMs: Long?
)
