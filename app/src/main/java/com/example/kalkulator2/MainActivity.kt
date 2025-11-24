package com.example.kalkulator2

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    var resultShown = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val screen = findViewById<TextView>(R.id.txtInput)

        fun pressNumber(num: String) {
            if (resultShown) {
                screen.text = num
                resultShown = false
            } else {
                if (screen.text == "0") screen.text = num
                else screen.text = screen.text.toString() + num
            }
        }

        fun pressOperator(op: String) {
            if (!resultShown) {
                screen.text = screen.text.toString() + op
            } else {
                resultShown = false
                screen.text = screen.text.toString() + op
            }
        }

        findViewById<Button>(R.id.btn0).setOnClickListener { pressNumber("0") }
        findViewById<Button>(R.id.btn1).setOnClickListener { pressNumber("1") }
        findViewById<Button>(R.id.btn2).setOnClickListener { pressNumber("2") }
        findViewById<Button>(R.id.btn3).setOnClickListener { pressNumber("3") }
        findViewById<Button>(R.id.btn4).setOnClickListener { pressNumber("4") }
        findViewById<Button>(R.id.btn5).setOnClickListener { pressNumber("5") }
        findViewById<Button>(R.id.btn6).setOnClickListener { pressNumber("6") }
        findViewById<Button>(R.id.btn7).setOnClickListener { pressNumber("7") }
        findViewById<Button>(R.id.btn8).setOnClickListener { pressNumber("8") }
        findViewById<Button>(R.id.btn9).setOnClickListener { pressNumber("9") }

        findViewById<Button>(R.id.btnPlus).setOnClickListener { pressOperator("+") }
        findViewById<Button>(R.id.btnMinus).setOnClickListener { pressOperator("-") }
        findViewById<Button>(R.id.btnMultiply).setOnClickListener { pressOperator("*") }
        findViewById<Button>(R.id.btnDivide).setOnClickListener { pressOperator("/") }

        findViewById<Button>(R.id.btnEquals).setOnClickListener {
            val expr = screen.text.toString()
            try {
                var result: Double? = null
                when {
                    expr.contains("+") -> {
                        val parts = expr.split("+")
                        result = parts[0].toDouble() + parts[1].toDouble()
                    }
                    expr.contains("-") -> {
                        val parts = expr.split("-")
                        result = parts[0].toDouble() - parts[1].toDouble()
                    }
                    expr.contains("*") -> {
                        val parts = expr.split("*")
                        result = parts[0].toDouble() * parts[1].toDouble()
                    }
                    expr.contains("/") -> {
                        val parts = expr.split("/")
                        result = if (parts[1].toDouble() == 0.0) null else parts[0].toDouble() / parts[1].toDouble()
                    }
                }
                screen.text = result?.toString() ?: "Error"
                resultShown = true
            } catch (e: Exception) {
                screen.text = "Error"
                resultShown = true
            }
        }

        findViewById<Button>(R.id.btnClear).setOnClickListener {
            screen.text = "0"
            resultShown = false
        }

        findViewById<Button>(R.id.btnDel).setOnClickListener {
            if (!resultShown && screen.text.isNotEmpty()) {
                screen.text = screen.text.toString().dropLast(1)
                if (screen.text.isEmpty()) screen.text = "0"
            }
        }
    }
}
