package com.example.SaudeMais

import android.app.TimePickerDialog
import android.graphics.Color
import android.os.Bundle
import android.text.InputType
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import java.util.Calendar

class MedicamentosActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_medicamentos)

        val container = findViewById<LinearLayout>(R.id.llListaMedicamentos)
        val btnAdicionar = findViewById<Button>(R.id.btnAdicionar)

        btnAdicionar.setOnClickListener {
            mostrarDialogoAdicionar(container)
        }
    }

    private fun mostrarDialogoAdicionar(container: LinearLayout) {
        val layoutDialogo = LinearLayout(this)
        layoutDialogo.orientation = LinearLayout.VERTICAL
        layoutDialogo.setPadding(50, 40, 50, 10)

        val inputNome = EditText(this)
        inputNome.hint = "Nome do Medicamento"
        layoutDialogo.addView(inputNome)

        val inputQtd = EditText(this)
        inputQtd.hint = "Quantidade (ex: 1 comprimido)"
        layoutDialogo.addView(inputQtd)

        val inputHora = EditText(this)
        inputHora.hint = "Toque para escolher o horário"
        inputHora.inputType = InputType.TYPE_NULL
        inputHora.isFocusable = false

        inputHora.setOnClickListener {
            val calendario = Calendar.getInstance()
            val horaAtual = calendario.get(Calendar.HOUR_OF_DAY)
            val minutoAtual = calendario.get(Calendar.MINUTE)

            val relogio = TimePickerDialog(this,
                { _, horaSelecionada, minutoSelecionado ->
                    val horaFormatada = String.format("%02d:%02d", horaSelecionada, minutoSelecionado)
                    inputHora.setText(horaFormatada)
                }, horaAtual, minutoAtual, true)

            relogio.show()
        }
        layoutDialogo.addView(inputHora)

        val dialog = AlertDialog.Builder(this)
            .setTitle("Novo Medicamento")
            .setView(layoutDialogo)
            .setPositiveButton("Salvar") { _, _ ->
                val nome = inputNome.text.toString()
                val qtd = inputQtd.text.toString()
                val hora = inputHora.text.toString()

                if (nome.isNotEmpty() && qtd.isNotEmpty() && hora.isNotEmpty()) {
                    adicionarVisualmente(container, nome, qtd, hora)
                } else {
                    Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancelar", null)
            .create()

        dialog.show()
    }

    private fun adicionarVisualmente(container: LinearLayout, nome: String, qtd: String, hora: String) {

        val itemLayout = LinearLayout(this)
        itemLayout.orientation = LinearLayout.VERTICAL
        itemLayout.setBackgroundColor(Color.WHITE)
        itemLayout.setPadding(40, 30, 40, 30)

        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        params.setMargins(0, 0, 0, 20)
        itemLayout.layoutParams = params
        itemLayout.elevation = 6f

        val headerLayout = LinearLayout(this)
        headerLayout.orientation = LinearLayout.HORIZONTAL
        headerLayout.layoutParams = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )

        val tvNome = TextView(this)
        tvNome.text = nome
        tvNome.textSize = 18f
        tvNome.setTextColor(Color.BLACK)
        tvNome.typeface = android.graphics.Typeface.DEFAULT_BOLD

        val paramsNome = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f)
        tvNome.layoutParams = paramsNome
        headerLayout.addView(tvNome)

        val btnExcluir = TextView(this)
        btnExcluir.text = "✕" // Ícone de X
        btnExcluir.textSize = 20f
        btnExcluir.setTextColor(Color.RED)
        btnExcluir.setPadding(20, 0, 0, 0) // Espacinho na esquerda

        btnExcluir.setOnClickListener {
            container.removeView(itemLayout)
            Toast.makeText(this, "Medicamento removido", Toast.LENGTH_SHORT).show()
        }
        headerLayout.addView(btnExcluir)

        itemLayout.addView(headerLayout)

        val tvDetalhes = TextView(this)
        tvDetalhes.text = "💊 Dose: $qtd  |  ⏰ $hora"
        tvDetalhes.textSize = 14f
        tvDetalhes.setTextColor(Color.parseColor("#666666"))

        val paramsDetalhes = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.WRAP_CONTENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        paramsDetalhes.topMargin = 10
        tvDetalhes.layoutParams = paramsDetalhes

        itemLayout.addView(tvDetalhes)

        container.addView(itemLayout)
    }
}