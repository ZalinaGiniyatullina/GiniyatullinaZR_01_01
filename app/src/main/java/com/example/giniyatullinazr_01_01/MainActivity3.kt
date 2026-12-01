package com.example.giniyatullinazr_01_01

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class MainActivity3 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main3)

        val btnBack = findViewById<Button>(R.id.btnBack)

        btnBack.setOnClickListener {
            //возвращаемся на экран 1
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish() //закрываем текущий экран
        }
    }
}