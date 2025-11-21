package com.example.SaudeMais

import android.app.DatePickerDialog
import android.graphics.Color
import android.os.Bundle
import android.text.InputType
import android.view.Gravity
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import java.util.Calendar

class ReceitasActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_receitas)

        val container = findViewById<LinearLayout>(R.id.llListaReceitas)
        val btnAdicionar = findViewById<Button>(R.id.btnAdicionar)

        btnAdicionar.setOnClickListener {
            mostrarDialogoAdicionar(container)
        }
    }

    private fun mostrarDialogoAdicionar(container: LinearLayout) {
        val layoutDialogo = LinearLayout(this)
        layoutDialogo.orientation = LinearLayout.VERTICAL
        layoutDialogo.setPadding(50, 40, 50, 10)

        val inputDescricao = EditText(this)
        inputDescricao.hint = "Médico ou Especialidade"
        layoutDialogo.addView(inputDescricao)

        val inputData = EditText(this)
        inputData.hint = "Data da Receita"
        inputData.inputType = InputType.TYPE_NULL
        inputData.isFocusable = false

        inputData.setOnClickListener {
            val calendario = Calendar.getInstance()
            val ano = calendario.get(Calendar.YEAR)
            val mes = calendario.get(Calendar.MONTH)
            val dia = calendario.get(Calendar.DAY_OF_MONTH)

            val datePicker = DatePickerDialog(this,
                { _, year, month, dayOfMonth ->
                    val dataFormatada = String.format("%02d/%02d/%d", dayOfMonth, month + 1, year)
                    inputData.setText(dataFormatada)
                }, ano, mes, dia)
            datePicker.show()
        }
        layoutDialogo.addView(inputData)

        val dialog = AlertDialog.Builder(this)
            .setTitle("Nova Receita")
            .setView(layoutDialogo)
            .setPositiveButton("Salvar") { _, _ ->
                val descricao = inputDescricao.text.toString()
                val data = inputData.text.toString()

                if (descricao.isNotEmpty() && data.isNotEmpty()) {
                    adicionarVisualmente(container, descricao, data)
                } else {
                    Toast.makeText(this, "Preencha os campos", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancelar", null)
            .create()

        dialog.show()
    }

    private fun adicionarVisualmente(container: LinearLayout, descricao: String, data: String) {

        val itemLayout = LinearLayout(this)
        itemLayout.orientation = LinearLayout.HORIZONTAL
        itemLayout.setBackgroundColor(Color.WHITE)
        itemLayout.setPadding(40, 40, 40, 40)
        itemLayout.gravity = Gravity.CENTER_VERTICAL

        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        params.setMargins(0, 0, 0, 20)
        itemLayout.layoutParams = params
        itemLayout.elevation = 6f

        val tvIcone = TextView(this)
        tvIcone.text = "📄"
        tvIcone.textSize = 24f
        tvIcone.setPadding(0, 0, 30, 0) // Espaço à direita do ícone
        itemLayout.addView(tvIcone)

        val colunaMeio = LinearLayout(this)
        colunaMeio.orientation = LinearLayout.VERTICAL
        val paramsMeio = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f)
        colunaMeio.layoutParams = paramsMeio

        val tvDescricao = TextView(this)
        tvDescricao.text = descricao
        tvDescricao.textSize = 16f
        tvDescricao.setTextColor(Color.BLACK)
        tvDescricao.typeface = android.graphics.Typeface.DEFAULT_BOLD
        colunaMeio.addView(tvDescricao)

        val tvData = TextView(this)
        tvData.text = "Data: $data"
        tvData.textSize = 12f
        tvData.setTextColor(Color.GRAY)
        colunaMeio.addView(tvData)

        itemLayout.addView(colunaMeio)

        val btnExcluir = TextView(this)
        btnExcluir.text = "✕"
        btnExcluir.textSize = 20f
        btnExcluir.setTextColor(Color.RED)
        btnExcluir.setPadding(20, 0, 0, 0)

        btnExcluir.setOnClickListener {
            container.removeView(itemLayout)
            Toast.makeText(this, "Receita removida", Toast.LENGTH_SHORT).show()
        }

        itemLayout.addView(btnExcluir)

        container.addView(itemLayout)
    }
}