package com.example.videoplayer

import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.activity.ComponentActivity
import androidx.activity.result.contract.ActivityResultContracts
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView

class MainActivity : ComponentActivity() {
    private var player: ExoPlayer? = null

    private val pickVideo = registerForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let { playUri(it) }
    }

    private fun playUri(uri: Uri) {
        player?.release()
        player = ExoPlayer.Builder(this).build().also { exo ->
            findViewById<PlayerView>(R.id.playerView).player = exo
            exo.setMediaItem(MediaItem.fromUri(uri))
            exo.prepare()
            exo.playWhenReady = true
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        findViewById<Button>(R.id.btnPick).setOnClickListener {
            pickVideo.launch("video/*")
        }
    }

    override fun onDestroy() {
        player?.release()
        super.onDestroy()
    }
}
