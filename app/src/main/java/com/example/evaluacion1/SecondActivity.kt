package com.example.evaluacion1

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        val btnInicio = findViewById<Button>(R.id.btnInicio)
        val btnCuvalles = findViewById<Button>(R.id.btnCuvalles)

        btnInicio.setOnClickListener {
            finish()
        }

        btnCuvalles.setOnClickListener {
            val url = "https://www.cuvalles.udg.mx/"
            val intent = Intent(Intent.ACTION_VIEW)
            intent.data = Uri.parse(url)
            startActivity(intent)
        }
    }
}