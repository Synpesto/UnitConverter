package com.example.myapplication

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }

    fun onClickConvert(v: View) {
        val inputValue: EditText = findViewById(R.id.edInput)
        val inputValueString: String = inputValue.text.toString()

        if (inputValueString.isEmpty()) {
            inputValue.error = "Please enter a value"
            return
        }

        val spInput: Spinner = findViewById(R.id.spInput)
        val spInputValue = spInput.selectedItem.toString()

        val spOutput: Spinner = findViewById(R.id.spOutput)
        val spOutputValue = spOutput.selectedItem.toString()

        val value1: Double = inputValueString.toDouble()
        val value2: Double = when (spInputValue to spOutputValue) {
            "Millimeters" to "Meters" -> value1 * 0.001
            "Millimeters" to "Millimeters" -> value1
            "Millimeters" to "Foot" -> value1 * 0.0032808399
            "Millimeters" to "Mile" -> value1 / 1609344.0

            "Meters" to "Meters" -> value1
            "Meters" to "Millimeters" -> value1 * 1000
            "Meters" to "Foot" -> value1 * 3.2808399
            "Meters" to "Mile" -> value1 * 0.000621371192

            "Foot" to "Meters" -> value1 * 0.3048
            "Foot" to "Millimeters" -> value1 * 304.8
            "Foot" to "Foot" -> value1
            "Foot" to "Mile" -> value1 / 5280.0

            "Mile" to "Meters" -> value1 * 1609.344
            "Mile" to "Millimeters" -> value1 * 1609344.0
            "Mile" to "Foot" -> value1 * 5280.0
            "Mile" to "Mile" -> value1

            else -> 0.0
        }

        val tvOutput: TextView = findViewById<TextView>(R.id.tvOutput)
        tvOutput.text = String.format("%.4f", value2)
    }
}

//        when (spInputValue) {
//            "Millimeters" ->
//                when (spOutputValue) {
//                    "Meters" -> value2 = value1 * 0.001
//                    "Millimeters" -> value2 = value1
//                    "Foot" -> value2 = value1 * 0.0032808399
//                    "Mile" -> value2 = value1 / 1609344
//                }
//            "Meters" ->
//                when (spOutputValue) {
//                    "Meters" -> value2 = value1
//                    "Millimeters" -> value2 = value1 * 1000
//                    "Foot" -> value2 = value1 * 3.2808399
//                    "Mile" -> value2 = value1 * 0.000621371192
//                }
//            "Foot" ->
//                when (spOutputValue) {
//                    "Meters" -> value2 = value1 * 0.3048
//                    "Millimeters" -> value2 = value1 * 304.8
//                    "Foot" -> value2 = value1
//                    "Mile" -> value2 = value1 / 5280
//                }
//            "Mile" ->
//                when (spOutputValue) {
//                    "Meters" -> value2 = value1
//                    "Millimeters" -> value2 = value1 * 1609344
//                    "Foot" -> value2 = value1 * 5280
//                    "Mile" -> value2 = value1
//                }
//        }
