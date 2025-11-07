package com.example.miwearapp.presentation

import android.app.Activity
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.TextView
import kotlin.random.Random
import com.example.miwearapp.R


class SegundaActivity : Activity() {

    private lateinit var txtRitmo: TextView
    private val handler = Handler()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_segunda) // Asegúrate de que el layout exista

        txtRitmo = findViewById(R.id.txtRitmo)
        txtRitmo.text = "Esperando ritmo cardíaco..."

        // Simulación de ritmo cardíaco cada segundo
        handler.post(object : Runnable {
            override fun run() {
                val bpm = Random.nextInt(60, 100)
                txtRitmo.text = "Ritmo cardíaco: $bpm bpm"
                handler.postDelayed(this, 1000)
            }
        })
    }

    override fun onDestroy() {
        super.onDestroy()
        handler.removeCallbacksAndMessages(null)
    }
}
