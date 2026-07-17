package com.example.simplecalculator

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var num1Text: EditText
    private lateinit var num2Text: EditText
    private lateinit var resultText: EditText

    private lateinit var button7: Button
    private lateinit var button8: Button
    private lateinit var button9: Button
    private lateinit var button10: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        num1Text = findViewById(R.id.editTextNumber2)
        num2Text = findViewById(R.id.editTextNumber3)
        resultText = findViewById(R.id.editTextText2)

        button7 = findViewById(R.id.button7)   // +
        button8 = findViewById(R.id.button8)   // -
        button9 = findViewById(R.id.button9)   // *
        button10 = findViewById(R.id.button10) // /

        button7.setOnClickListener {
            resultText.setText(
                operate(
                    num1Text.text.toString(),
                    num2Text.text.toString(),
                    "+"
                )
            )
        }

        button8.setOnClickListener {
            resultText.setText(
                operate(
                    num1Text.text.toString(),
                    num2Text.text.toString(),
                    "-"
                )
            )
        }

        button9.setOnClickListener {
            resultText.setText(
                operate(
                    num1Text.text.toString(),
                    num2Text.text.toString(),
                    "*"
                )
            )
        }

        button10.setOnClickListener {
            resultText.setText(
                operate(
                    num1Text.text.toString(),
                    num2Text.text.toString(),
                    "/"
                )
            )
        }
    }

    private fun operate(num1: String, num2: String, operation: String): String {

        if (num1.isEmpty() || num2.isEmpty()) {
            Toast.makeText(this, "Please enter both numbers", Toast.LENGTH_SHORT).show()
            return ""
        }

        val n1 = num1.toDouble()
        val n2 = num2.toDouble()

        return when (operation) {
            "+" -> (n1 + n2).toString()
            "-" -> (n1 - n2).toString()
            "*" -> (n1 * n2).toString()
            "/" -> {
                if (n2 == 0.0) {
                    Toast.makeText(this, "Cannot divide by zero", Toast.LENGTH_SHORT).show()
                    "Cannot divide by zero"
                } else {
                    (n1 / n2).toString()
                }
            }
            else -> "Invalid Operation"
        }
    }
}