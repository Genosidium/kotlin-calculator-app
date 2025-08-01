package com.politecnico.internacional.calculadorakotlin

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import com.google.android.material.button.MaterialButton
import com.politecnico.internacional.calculadorakotlin.databinding.ActivityMainBinding
import com.politecnico.internacional.calculadorakotlin.viewmodel.CalculatorViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: CalculatorViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupObservers()
        setupClickListeners()
    }

    private fun setupObservers() {
        viewModel.currentExpression.observe(this) { expression ->
            binding.tvExpression.text = expression
        }

        viewModel.result.observe(this) { result ->
            binding.tvResult.text = result
        }

        viewModel.errorMessage.observe(this) { error ->
            error?.let {
                Toast.makeText(this, it, Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun setupClickListeners() {
        // Números
        binding.btn0.setOnClickListener { appendNumber("0") }
        binding.btn1.setOnClickListener { appendNumber("1") }
        binding.btn2.setOnClickListener { appendNumber("2") }
        binding.btn3.setOnClickListener { appendNumber("3") }
        binding.btn4.setOnClickListener { appendNumber("4") }
        binding.btn5.setOnClickListener { appendNumber("5") }
        binding.btn6.setOnClickListener { appendNumber("6") }
        binding.btn7.setOnClickListener { appendNumber("7") }
        binding.btn8.setOnClickListener { appendNumber("8") }
        binding.btn9.setOnClickListener { appendNumber("9") }

        // Punto decimal
        binding.btnDecimal.setOnClickListener { appendNumber(".") }

        // Operadores
        binding.btnAdd.setOnClickListener { appendOperator("+") }
        binding.btnSubtract.setOnClickListener { appendOperator("−") }
        binding.btnMultiply.setOnClickListener { appendOperator("×") }
        binding.btnDivide.setOnClickListener { appendOperator("÷") }
        binding.btnPower.setOnClickListener { appendOperator("^") }

        // Funciones especiales
        binding.btnEquals.setOnClickListener {
            viewModel.calculateResult()
        }

        binding.btnClear.setOnClickListener {
            viewModel.clearExpression()
        }

        binding.btnBackspace.setOnClickListener {
            viewModel.backspace()
        }

        binding.btnHistory.setOnClickListener {
            val intent = Intent(this, HistoryActivity::class.java)
            startActivity(intent)
        }
    }

    private fun appendNumber(number: String) {
        viewModel.appendToExpression(number)
    }

    private fun appendOperator(operator: String) {
        val currentExpression = viewModel.currentExpression.value ?: ""

        // Evitar operadores consecutivos
        if (currentExpression.isNotEmpty() &&
            !currentExpression.last().toString().matches(Regex("[+−×÷^]"))) {
            viewModel.appendToExpression(operator)
        }
    }
}
