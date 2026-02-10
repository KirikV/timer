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


class MainActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        var userTime: Long = 0
        val slider: SeekBar = findViewById(R.id.slider)
        val number: TextView = findViewById(R.id.number)
        val pBar: ProgressBar = findViewById(R.id.pBar)
        val button: Button = findViewById(R.id.button)

        pBar.visibility = View.INVISIBLE

        button.setOnClickListener {
            pBar.visibility = View.VISIBLE
            button.isEnabled = false
            object : CountDownTimer(userTime, 1000) {
                override fun onTick(millisUntilFinished: Long) {
                    val progress = millisUntilFinished.toInt() / 1000
                    number.text = "Осталось $progress секунд"
                }

                override fun onFinish() {
                    pBar.visibility = View.INVISIBLE
                    button.isEnabled = true
                    number.text = "ЙОУ"
                }
            }.start()
        }


        slider.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(
                seekBar: SeekBar?,
                progress: Int,
                fromUser: Boolean
            ) {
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