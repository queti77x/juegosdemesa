package com.example.juegosdemesa.features.trivia.audio

import android.content.Context
import android.media.MediaPlayer

class TriviaSoundManager(private val context: Context) {

    private var tensionPlayer: MediaPlayer? = null

    fun playCorrectSound() {
        playShortSound(com.example.juegosdemesa.R.raw.correct_sound)
    }

    fun playWrongSound() {
        playShortSound(com.example.juegosdemesa.R.raw.wrong_sound)
    }

    private fun playShortSound(resId: Int) {
        val player = MediaPlayer.create(context, resId)
        player.setOnCompletionListener {
            it.release()
        }
        player.start()
    }

    fun startTensionMusic() {
        stopTensionMusic()
        tensionPlayer = MediaPlayer.create(context, com.example.juegosdemesa.R.raw.tension_music)
        tensionPlayer?.isLooping = true
        tensionPlayer?.setVolume(0.6f, 0.6f)
        tensionPlayer?.start()
    }

    fun stopTensionMusic() {
        tensionPlayer?.stop()
        tensionPlayer?.release()
        tensionPlayer = null
    }

    fun releaseAll() {
        stopTensionMusic()
    }
}
