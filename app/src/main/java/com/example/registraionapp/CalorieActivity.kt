package com.example.registraionapp

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.roundToInt

class CalorieActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_calorie)

        val etAge = findViewById<EditText>(R.id.etAge)
        val etWeight = findViewById<EditText>(R.id.etWeight)
        val etHeight = findViewById<EditText>(R.id.etHeight)
        val rgGender = findViewById<RadioGroup>(R.id.rgGender)
        val rbMale = findViewById<RadioButton>(R.id.rbMale)
        val btnCalculate = findViewById<Button>(R.id.btnCalculate)
        val btnBack = findViewById<Button>(R.id.btnBack)
        val layoutResult = findViewById<LinearLayout>(R.id.layoutResult)
        val tvResult = findViewById<TextView>(R.id.tvResult)
        val tvResultDesc = findViewById<TextView>(R.id.tvResultDesc)

        btnCalculate.setOnClickListener {
            val ageStr = etAge.text.toString().trim()
            val weightStr = etWeight.text.toString().trim()
            val heightStr = etHeight.text.toString().trim()

            // Валидация
            if (ageStr.isEmpty()) {
                etAge.error = "Введите возраст"
                return@setOnClickListener
            }
            if (weightStr.isEmpty()) {
                etWeight.error = "Введите вес"
                return@setOnClickListener
            }
            if (heightStr.isEmpty()) {
                etHeight.error = "Введите рост"
                return@setOnClickListener
            }

            val age = ageStr.toInt()
            val weight = weightStr.toDouble()
            val height = heightStr.toInt()
            val isMale = rgGender.checkedRadioButtonId == rbMale.id

            // Формула Миффлина-Сан Жеора
            val bmr = if (isMale) {
                (10 * weight + 6.25 * height - 5 * age + 5).roundToInt()
            } else {
                (10 * weight + 6.25 * height - 5 * age - 161).roundToInt()
            }

            // Норма с учётом средней активности
            val calories = (bmr * 1.55).roundToInt()

            // Показываем результат
            layoutResult.visibility = View.VISIBLE
            tvResult.text = "$calories ккал"
            tvResultDesc.text = "в день для поддержания веса"
        }

        btnBack.setOnClickListener {
            finish()
        }
    }
}