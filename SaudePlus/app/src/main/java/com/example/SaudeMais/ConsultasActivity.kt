package com.example.SaudeMais

import android.app.DatePickerDialog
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

class ConsultasActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_consultas)

        val container = findViewById<LinearLayout>(R.id.llListaConsultas)
        val btnAgendar = findViewById<Button>(R.id.btnAgendar)

        btnAgendar.setOnClickListener {
            mostrarDialogoAgendar(container)
        }
    }

    private fun mostrarDialogoAgendar(container: LinearLayout) {
        val layoutDialogo = LinearLayout(this)
        layoutDialogo.orientation = LinearLayout.VERTICAL
        layoutDialogo.setPadding(50, 40, 50, 10)

        val inputEspecialidade = EditText(this)
        inputEspecialidade.hint = "Especialidade (ex: Cardiologista)"
        layoutDialogo.addView(inputEspecialidade)

        val inputLocal = EditText(this)
        inputLocal.hint = "Local (ex: Hospital Central)"
        layoutDialogo.addView(inputLocal)

        val inputData = EditText(this)
        inputData.hint = "Toque para escolher a Data"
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

        val inputHora = EditText(this)
        inputHora.hint = "Toque para escolher o Horário"
        inputHora.inputType = InputType.TYPE_NULL
        inputHora.isFocusable = false

        inputHora.setOnClickListener {
            val calendario = Calendar.getInstance()
            val horaAtual = calendario.get(Calendar.HOUR_OF_DAY)
            val minutoAtual = calendario.get(Calendar.MINUTE)

            val timePicker = TimePickerDialog(this,
                { _, hour, minute ->
                    val horaFormatada = String.format("%02d:%02d", hour, minute)
                    inputHora.setText(horaFormatada)
                }, horaAtual, minutoAtual, true)
            timePicker.show()
        }
        layoutDialogo.addView(inputHora)


        val dialog = AlertDialog.Builder(this)
            .setTitle("Nova Consulta")
            .setView(layoutDialogo)
            .setPositiveButton("Agendar") { _, _ ->
                val especialidade = inputEspecialidade.text.toString()
                val local = inputLocal.text.toString()
                val data = inputData.text.toString()
                val hora = inputHora.text.toString()

                if (especialidade.isNotEmpty() && data.isNotEmpty() && hora.isNotEmpty()) {
                    adicionarVisualmente(container, especialidade, local, data, hora)
                } else {
                    Toast.makeText(this, "Preencha os dados principais", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancelar", null)
            .create()

        dialog.show()
    }

    private fun adicionarVisualmente(container: LinearLayout, especialidade: String, local: String, data: String, hora: String) {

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

        val tvDataHora = TextView(this)
        tvDataHora.text = "📅 $data às $hora"
        tvDataHora.textSize = 14f
        tvDataHora.setTextColor(Color.parseColor("#1565C0")) // Azul escuro
        tvDataHora.typeface = android.graphics.Typeface.DEFAULT_BOLD
        itemLayout.addView(tvDataHora)


        val headerLayout = LinearLayout(this)
        headerLayout.orientation = LinearLayout.HORIZONTAL
        headerLayout.layoutParams = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        val paramsHeader = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        paramsHeader.topMargin = 10
        headerLayout.layoutParams = paramsHeader


        val tvEspecialidade = TextView(this)
        tvEspecialidade.text = especialidade
        tvEspecialidade.textSize = 18f
        tvEspecialidade.setTextColor(Color.BLACK)
        tvEspecialidade.typeface = android.graphics.Typeface.DEFAULT_BOLD

        val paramsNome = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f)
        tvEspecialidade.layoutParams = paramsNome
        headerLayout.addView(tvEspecialidade)

        val btnExcluir = TextView(this)
        btnExcluir.text = "✕"
        btnExcluir.textSize = 20f
        btnExcluir.setTextColor(Color.RED)
        btnExcluir.setPadding(20, 0, 0, 0)

        btnExcluir.setOnClickListener {
            container.removeView(itemLayout)
            Toast.makeText(this, "Consulta cancelada", Toast.LENGTH_SHORT).show()
        }
        headerLayout.addView(btnExcluir)

        itemLayout.addView(headerLayout)

        if (local.isNotEmpty()) {
            val tvLocal = TextView(this)
            tvLocal.text = "📍 $local"
            tvLocal.textSize = 14f
            tvLocal.setTextColor(Color.parseColor("#666666"))

            val paramsLocal = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            paramsLocal.topMargin = 8
            tvLocal.layoutParams = paramsLocal

            itemLayout.addView(tvLocal)
        }

        container.addView(itemLayout)
    }
}