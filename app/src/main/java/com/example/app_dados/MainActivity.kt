package com.example.app_dados

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private var numeroAnterior: Int = 1
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val botao = findViewById<Button>(R.id.button)
        val image = findViewById<ImageView>(R.id.image)
        botao.setOnClickListener {
            val numero = (1..6).random()
            if (numero != numeroAnterior) {
                when (numero) {
                    1 -> image.setImageResource(R.drawable.dice1)
                    2 -> image.setImageResource(R.drawable.dice2)
                    3 -> image.setImageResource(R.drawable.dice3)
                    4 -> image.setImageResource(R.drawable.dice4)
                    5 -> image.setImageResource(R.drawable.dice5)
                    6 -> image.setImageResource(R.drawable.dice6)
                }
                numeroAnterior = numero
            } else {
                Toast.makeText(this, "Numero Ja foi", Toast.LENGTH_LONG).show()
            }
        }

    }
}