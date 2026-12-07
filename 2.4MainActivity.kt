package com.example.valentinesparza_temperatureconversion

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

// valentin esparza
// Temperature Conversion
// 12/6/26
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnConvert = findViewById<Button>(R.id.btnConvert)
        val txtTemperature = findViewById<EditText>(R.id.txtTemperature)
        val radFToC = findViewById<RadioButton>(R.id.radFToC)
        val txtResult = findViewById<TextView>(R.id.txtResult)

        btnConvert.setOnClickListener {
            // Validate that a number was entered
            val entered = txtTemperature.text.toString().toDoubleOrNull()
            if (entered == null) {
                Toast.makeText(this, "Please enter a valid number.",
                    Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }

            if (radFToC.isChecked) {
                // Fahrenheit to Celsius, allowed range -100 to 250
                if (entered < -100 || entered > 250) {
                    Toast.makeText(this, "Fahrenheit must be between -100 and 250.",
                        Toast.LENGTH_LONG).show()
                } else {
                    val celsius = (entered - 32) * 5 / 9
                    txtResult.text = String.format("%.1f °F = %.1f °C", entered, celsius)
                }
            } else {
                // Celsius to Fahrenheit, allowed range -75 to 125
                if (entered < -75 || entered > 125) {
                    Toast.makeText(this, "Celsius must be between -75 and 125.",
                        Toast.LENGTH_LONG).show()
                } else {
                    val fahrenheit = (entered * 9 / 5) + 32
                    txtResult.text = String.format("%.1f °C = %.1f °F", entered, fahrenheit)
                }
            }
        }
    }
}
