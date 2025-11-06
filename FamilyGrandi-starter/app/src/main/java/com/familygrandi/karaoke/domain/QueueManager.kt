package com.familygrandi.karaoke.domain

import com.familygrandi.karaoke.model.Song
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class QueueManager {
  private val _queue = MutableStateFlow<List<Song>>(emptyList())
  val queue: StateFlow<List<Song>> = _queue

  fun add(song: Song) = _queue.update { it + song }
  fun addAll(songs: List<Song>) = _queue.update { it + songs }
  fun remove(index: Int) = _queue.update {
    val m = it.toMutableList()
    if (index in m.indices) m.removeAt(index)
    m
  }
  fun move(from: Int, to: Int) = _queue.update {
    val m = it.toMutableList()
    if (from in m.indices && to in m.indices) {
      val s = m.removeAt(from)
      m.add(to, s)
    }
    m
  }
  fun next(): Song? = _queue.value.firstOrNull()?.also { remove(0) }
}
