package com.example.timer

import android.annotation.SuppressLint
import android.graphics.Color
import android.os.Bundle
import android.os.CountDownTimer
import android.os.Handler
import android.os.Looper
import android.widget.Button
import android.widget.ProgressBar
import android.widget.SeekBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.view.View
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch


class MainActivity : AppCompatActivity() {

    var timerJob: Job? = null
    //val toneG = android.media.ToneGenerator(android.media.AudioManager.STREAM_ALARM, 100)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        var userTime: Long = 0
        val slider: SeekBar = findViewById(R.id.slider)
        val number: TextView = findViewById(R.id.number)
        val pBar: ProgressBar = findViewById(R.id.pBar)
        val button: Button = findViewById(R.id.button)
        val vibrator = getSystemService(VIBRATOR_SERVICE) as android.os.Vibrator
        val soundPlayer = android.media.MediaPlayer.create(this, R.raw.timer_finish)


        pBar.visibility = View.INVISIBLE

        button.setOnClickListener {
            timerJob?.cancel()
            timerJob = lifecycleScope.launch {
                button.isEnabled = false
                pBar.visibility = View.VISIBLE
                var progress = (userTime / 1000).toInt()
                for (i in progress downTo 1) {
                    number.text = i.toString()
                    if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                        val effect = android.os.VibrationEffect.createOneShot(100, android.os.VibrationEffect.DEFAULT_AMPLITUDE)
                        vibrator.vibrate(effect)
                    } else {
                        vibrator.vibrate(100)
                    }
                    delay(1000)
                }
                    //toneG.startTone(android.media.ToneGenerator.TONE_CDMA_HIGH_L, 300)
                soundPlayer.start()
                number.text = "ЙОУ"
                button.isEnabled = true
                pBar.visibility = View.INVISIBLE
            }
        }




        slider.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(
                seekBar: SeekBar?,
                progress: Int,
                fromUser: Boolean
            ) {
                if (timerJob?.isActive == true) {
                    timerJob?.let { job ->
                        job.cancel()
                        pBar.visibility = View.INVISIBLE
                        button.isEnabled = true
                    }
                }
                if (fromUser) {
                    number.text = progress.toString()
                    val red = (progress * 255) / 300
                    number.setTextColor(Color.rgb(red, 0, 0))
                    userTime = progress * 1000L
                }
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {}

            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}