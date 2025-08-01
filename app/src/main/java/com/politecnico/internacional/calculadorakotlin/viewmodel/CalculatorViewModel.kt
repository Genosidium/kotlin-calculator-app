package com.politecnico.internacional.calculadorakotlin.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.politecnico.internacional.calculadorakotlin.CalculatorApplication
import com.politecnico.internacional.calculadorakotlin.model.Operation

class CalculatorViewModel(application: Application) : AndroidViewModel(application) {

    private val calculatorService = (application as CalculatorApplication).calculatorService

    private val _currentExpression = MutableLiveData<String>()
    val currentExpression: LiveData<String> = _currentExpression

    private val _result = MutableLiveData<String>()
    val result: LiveData<String> = _result

    private val _history = MutableLiveData<List<Operation>>()
    val history: LiveData<List<Operation>> = _history

    private val _errorMessage = MutableLiveData<String?>()
    val errorMessage: LiveData<String?> = _errorMessage

    init {
        _currentExpression.value = ""
        _result.value = "0"
        refreshHistory()
    }

    fun appendToExpression(value: String) {
        val current = _currentExpression.value ?: ""
        _currentExpression.value = current + value
        _errorMessage.value = null
    }

    fun clearExpression() {
        _currentExpression.value = ""
        _result.value = "0"
        _errorMessage.value = null
    }

    fun backspace() {
        val current = _currentExpression.value ?: ""
        if (current.isNotEmpty()) {
            _currentExpression.value = current.dropLast(1)
        }
    }

    fun calculateResult() {
        try {
            val expression = _currentExpression.value
            if (expression.isNullOrEmpty()) {
                _errorMessage.value = "Ingresa una expresión"
                return
            }

            // IMPORTANTE: Usar calculateAndSave para guardar en historial
            val result = calculatorService.calculateAndSave(expression)
            _result.value = if (result % 1.0 == 0.0) {
                result.toInt().toString()
            } else {
                String.format("%.2f", result)
            }

            // Refrescar historial después de calcular
            refreshHistory()
            _errorMessage.value = null

        } catch (e: ArithmeticException) {
            _errorMessage.value = e.message
            _result.value = "Error"
        } catch (e: NumberFormatException) {
            _errorMessage.value = "Formato de número inválido"
            _result.value = "Error"
        } catch (e: Exception) {
            _errorMessage.value = "Error en la operación"
            _result.value = "Error"
        }
    }

    fun getOperationHistory(): List<Operation> {
        return calculatorService.getHistory()
    }

    fun clearHistory() {
        calculatorService.clearHistory()
        refreshHistory()
    }

    private fun refreshHistory() {
        _history.value = calculatorService.getHistory()
    }

    fun getHistorySize(): Int {
        return calculatorService.getHistorySize()
    }
}

