
package com.example.taller2_bim2

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.ComponentActivity

class Ejercicio2 : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.ejercicio2)

        val btnLeer = findViewById<Button>(R.id.btnLeer)

        btnLeer.setOnClickListener {
            Toast.makeText(
                this,
                "Leyendo noticia...",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
