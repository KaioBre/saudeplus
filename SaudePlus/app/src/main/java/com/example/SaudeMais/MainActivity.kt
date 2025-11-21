package com.example.SaudeMais




import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnMedicamentos = findViewById<LinearLayout>(R.id.cardMedicamentos)
        val btnReceitas = findViewById<LinearLayout>(R.id.cardReceitas)
        val btnConsultas = findViewById<LinearLayout>(R.id.cardConsultas)
        val btnCompartilhar = findViewById<LinearLayout>(R.id.cardCompartilhar)

        btnMedicamentos.setOnClickListener {
            val intent = Intent(this, MedicamentosActivity::class.java)
            startActivity(intent)
        }

        btnReceitas.setOnClickListener {
            val intent = Intent(this, ReceitasActivity::class.java)
            startActivity(intent)
        }

        btnConsultas.setOnClickListener {
            val intent = Intent(this, ConsultasActivity::class.java)
            startActivity(intent)
        }

        btnCompartilhar.setOnClickListener {
            val intent = Intent(this, CompartilharActivity::class.java)
            startActivity(intent)
        }
    }
}