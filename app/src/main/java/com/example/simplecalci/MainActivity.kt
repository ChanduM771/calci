package com.example.simplecalci

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val display = findViewById<EditText>(R.id.editText)

        val btn1 = findViewById<Button>(R.id.btn1)
        val btn2 = findViewById<Button>(R.id.btn2)
        val btn3 = findViewById<Button>(R.id.btn3)
        val btn4 = findViewById<Button>(R.id.btn4)
        val btn5 = findViewById<Button>(R.id.btn5)
        val btn6 = findViewById<Button>(R.id.btn6)
        val btn7 = findViewById<Button>(R.id.btn7)
        val btn8 = findViewById<Button>(R.id.btn8)
        val btn9 = findViewById<Button>(R.id.btn9)

        val btnAdd = findViewById<Button>(R.id.btnAdd)
        val btnSub = findViewById<Button>(R.id.btnSub)
        val btnMul = findViewById<Button>(R.id.btnMul)
        val btnDiv = findViewById<Button>(R.id.btnDiv)

        val btnDot = findViewById<Button>(R.id.btnDot)
        val btnEqual = findViewById<Button>(R.id.btnEqual)
        val btnClear = findViewById<Button>(R.id.btnClear)

        var op = ""
        var firstValue = 0.0

        btn9.setOnClickListener { display.append("9") }
        btn8.setOnClickListener { display.append("8") }
        btn7.setOnClickListener { display.append("7") }
        btn6.setOnClickListener { display.append("6") }
        btn5.setOnClickListener { display.append("5") }
        btn4.setOnClickListener { display.append("4") }
        btn3.setOnClickListener { display.append("3") }
        btn2.setOnClickListener { display.append("2") }
        btn1.setOnClickListener { display.append("1") }

        btnAdd.setOnClickListener {
            firstValue = display.text.toString().toDoubleOrNull() ?: 0.0
            op = "+"
            display.text.clear()
        }

        btnSub.setOnClickListener {
            firstValue = display.text.toString().toDoubleOrNull() ?: 0.0
            op = "-"
            display.text.clear()
        }

        btnMul.setOnClickListener {
            firstValue = display.text.toString().toDoubleOrNull() ?: 0.0
            op = "*"
            display.text.clear()
        }

        btnDiv.setOnClickListener {
            firstValue = display.text.toString().toDoubleOrNull() ?: 0.0
            op = "/"
            display.text.clear()
        }

        btnDot.setOnClickListener {
            display.append(".")
        }

        btnClear.setOnClickListener {
            display.text.clear()
            firstValue = 0.0
            op = ""
        }

        btnEqual.setOnClickListener {
            val secondValue =
                display.text.toString().toDoubleOrNull() ?: 0.0

            val result = when (op) {
                "+" -> firstValue + secondValue
                "-" -> firstValue - secondValue
                "*" -> firstValue * secondValue
                "/" -> if (secondValue != 0.0)
                    firstValue / secondValue
                else
                    0.0

                else -> secondValue
            }

            display.setText(result.toString())
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars =
                insets.getInsets(WindowInsetsCompat.Type.systemBars())

            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )

            insets
        }
    }
}
