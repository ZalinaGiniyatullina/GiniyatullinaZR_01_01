package com.example.giniyatullinazr_01_01

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import java.math.BigDecimal
import java.math.RoundingMode

class MainActivity2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main2)

        val etInputValue = findViewById<EditText>(R.id.etInputValue)
        val etResult = findViewById<EditText>(R.id.etResult)
        val tvFromUnit = findViewById<TextView>(R.id.tvFromUnit)
        val tvToUnit = findViewById<TextView>(R.id.tvToUnit)
        val btnCalculate = findViewById<Button>(R.id.btnCalculate)

        tvFromUnit.text = "Байт"
        tvToUnit.text = "Килобайт"


        btnCalculate.setOnClickListener {
            val inputStr = etInputValue.text.toString()

            if (inputStr.isEmpty()) {
                Toast.makeText(this, "Введите число", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            try {
                //берем текст из поля ввода и переводим его в число
                val valueInBytes = inputStr.toDouble()

                //делим на 1024, чтобы получить килобайты
                val resultInKilobytes = valueInBytes / 1024.0

                //выводим результат в поле
                etResult.setText(resultInKilobytes.toString())

            } catch (e: NumberFormatException) {
                Toast.makeText(this, "Некорректное число", Toast.LENGTH_SHORT).show()
            }
        }
    }
}