package com.familygrandi.karaoke.domain

import kotlin.math.max
import kotlin.math.roundToInt

class ScoringEngine {
  private var score = 0
  private var frames = 0

  fun onPitch(pitchHz: Float, energy: Float) {
    frames++
    if (energy > 0.1f && pitchHz > 50f) score += 1
  }

  fun value(): Int = (score * 100f / max(frames, 1)).roundToInt().coerceIn(0, 100)
  fun reset() { score = 0; frames = 0 }
}
