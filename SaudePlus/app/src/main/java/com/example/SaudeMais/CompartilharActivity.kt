package com.example.SaudeMais

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class CompartilharActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_compartilhar)

        val btnEnviar = findViewById<Button>(R.id.btnEnviarZap)

        btnEnviar.setOnClickListener {

            val resumo = """
                Olá! Aqui está meu resumo de saúde do app SaúdeMais:
                
                💊 Medicamentos Atuais:
                - Losartana: 08h e 20h
                - Vitamina D: 12h
                
                📅 Próxima consulta:
                - 25/Nov às 14:30 (Oftalmologista)
            """.trimIndent()

            val intent = Intent().apply {
                action = Intent.ACTION_SEND
                putExtra(Intent.EXTRA_TEXT, resumo)
                type = "text/plain"
            }

            val shareIntent = Intent.createChooser(intent, "Compartilhar via...")
            startActivity(shareIntent)
        }
    }
}