package com.example.datastoragepreferences

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var editText: EditText
    private lateinit var textView: TextView
    private lateinit var sharedPreferences: SharedPreferences

    companion object {
        private const val SAVED_TEXT = "saved_text"
        private const val PREF_NAME = "MyAppPreferences"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Инициализация элементов
        editText = findViewById(R.id.editText)
        textView = findViewById(R.id.textView)
        val btnSave: Button = findViewById(R.id.btnSave)
        val btnLoad: Button = findViewById(R.id.btnLoad)

        // Инициализация SharedPreferences
        sharedPreferences = getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

        // Назначение слушателей кнопок
        btnSave.setOnClickListener { saveText() }
        btnLoad.setOnClickListener { loadText() }

        // Автоматическая загрузка текста при открытии приложения
        loadText()
    }

    // Функция сохранения текста
    private fun saveText() {
        val textToSave = editText.text.toString()

        if (textToSave.isNotEmpty()) {
            val editor = sharedPreferences.edit()
            editor.putString(SAVED_TEXT, textToSave)
            editor.apply()  // или commit()

            Toast.makeText(this, "✅ Текст сохранён", Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(this, "⚠️ Введите текст для сохранения", Toast.LENGTH_SHORT).show()
        }
    }

    // Функция загрузки текста
    private fun loadText() {
        val savedText = sharedPreferences.getString(SAVED_TEXT, "")

        if (!savedText.isNullOrEmpty()) {
            textView.text = savedText
            Toast.makeText(this, "📖 Текст загружен", Toast.LENGTH_SHORT).show()
        } else {
            textView.text = "Нет сохранённого текста"
            Toast.makeText(this, "❌ Сохранённый текст не найден", Toast.LENGTH_SHORT).show()
        }
    }

    // Сохранение при закрытии приложения (опционально)
    override fun onDestroy() {
        super.onDestroy()
        saveText()
    }
}
