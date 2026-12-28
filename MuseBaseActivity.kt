package com.musehub

import android.Manifest
import android.annotation.SuppressLint
import android.content.Intent
import android.content.pm.PackageManager
import android.media.MediaRecorder
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.view.Gravity
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import java.io.File

@SuppressLint("SetJavaScriptEnabled")
open class MuseBaseActivity(private val slotNumber: Int) : ComponentActivity() {
    private var recorder: MediaRecorder? = null
    private var recordingFile: File? = null
    private var recording = false

    private val micPermission = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) startRecording()
        else Toast.makeText(this, "Microphone permission is required for voice notes.", Toast.LENGTH_LONG).show()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // One dedicated Android process per account; set before creating any WebView.
        WebView.setDataDirectorySuffix("muse_account_$slotNumber")

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(android.graphics.Color.WHITE)
        }
        val header = TextView(this).apply {
            text = "‹   Muse Hub  •  Account $slotNumber"
            textSize = 16f
            setTextColor(android.graphics.Color.WHITE)
            setBackgroundColor(android.graphics.Color.rgb(7, 94, 84))
            setPadding(18, 18, 18, 18)
            setOnClickListener { finish() }
        }
        root.addView(header, LinearLayout.LayoutParams(-1, -2))

        val web = WebView(this)
        web.settings.javaScriptEnabled = true
        web.settings.domStorageEnabled = true
        web.settings.loadsImagesAutomatically = true
        web.settings.mediaPlaybackRequiresUserGesture = true
        web.webViewClient = WebViewClient()
        web.webChromeClient = WebChromeClient()
        root.addView(web, LinearLayout.LayoutParams(-1, 0, 1f))

        val voiceBar = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(10, 8, 10, 8)
            setBackgroundColor(android.graphics.Color.rgb(245, 248, 247))
        }
        val recordButton = Button(this).apply { text = "🎙 Record voice note" }
        val shareButton = Button(this).apply {
            text = "Share last recording"
            isEnabled = false
        }
        voiceBar.addView(recordButton, LinearLayout.LayoutParams(0, -2, 1f))
        voiceBar.addView(shareButton, LinearLayout.LayoutParams(0, -2, 1f))
        root.addView(voiceBar, LinearLayout.LayoutParams(-1, -2))

        recordButton.setOnClickListener {
            if (!recording) {
                val granted = ContextCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED
                if (granted) startRecording() else micPermission.launch(Manifest.permission.RECORD_AUDIO)
            } else {
                stopRecording()
                recordButton.text = "🎙 Record voice note"
                shareButton.isEnabled = recordingFile?.exists() == true
            }
        }
        shareButton.setOnClickListener { shareRecording() }

        setContentView(root)
        web.loadUrl("https://muse.ai/")
    }

    @Suppress("DEPRECATION")
    private fun startRecording() {
        try {
            val dir = File(cacheDir, "voice_notes").apply { mkdirs() }
            recordingFile = File(dir, "muse_note_${System.currentTimeMillis()}.m4a")
            recorder = if (Build.VERSION.SDK_INT >= 31) MediaRecorder(this) else MediaRecorder()
            recorder?.apply {
                setAudioSource(MediaRecorder.AudioSource.MIC)
                setOutputFormat(MediaRecorder.OutputFormat.MPEG_4)
                setAudioEncoder(MediaRecorder.AudioEncoder.AAC)
                setAudioEncodingBitRate(128000)
                setAudioSamplingRate(44100)
                setOutputFile(recordingFile!!.absolutePath)
                prepare()
                start()
            }
            recording = true
            Toast.makeText(this, "Recording voice note… tap the button again to stop.", Toast.LENGTH_SHORT).show()
        } catch (e: Exception) {
            recording = false
            recorder?.release()
            recorder = null
            Toast.makeText(this, "Could not start recording: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }

    private fun stopRecording() {
        try { recorder?.stop() } catch (_: Exception) { recordingFile?.delete() }
        recorder?.release()
        recorder = null
        recording = false
        Toast.makeText(this, "Voice note saved on this phone.", Toast.LENGTH_SHORT).show()
    }

    private fun shareRecording() {
        val file = recordingFile
        if (file == null || !file.exists()) {
            Toast.makeText(this, "Record a voice note first.", Toast.LENGTH_SHORT).show()
            return
        }
        val uri: Uri = FileProvider.getUriForFile(this, "com.musehub.fileprovider", file)
        val send = Intent(Intent.ACTION_SEND).apply {
            type = "audio/mp4"
            putExtra(Intent.EXTRA_STREAM, uri)
            clipData = android.content.ClipData.newUri(contentResolver, "Muse voice note", uri)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        startActivity(Intent.createChooser(send, "Share voice note"))
    }

    override fun onDestroy() {
        if (recording) stopRecording()
        super.onDestroy()
    }
}
