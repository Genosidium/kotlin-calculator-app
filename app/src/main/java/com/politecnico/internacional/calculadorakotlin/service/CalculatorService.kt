package com.politecnico.internacional.calculadorakotlin.service

import com.politecnico.internacional.calculadorakotlin.model.Operation
import com.politecnico.internacional.calculadorakotlin.model.OperationHistory
import kotlin.math.pow

class CalculatorService {

    private val history = OperationHistory()

    // Operaciones básicas
    fun add(a: Double, b: Double): Double = a + b
    fun subtract(a: Double, b: Double): Double = a - b
    fun multiply(a: Double, b: Double): Double = a * b

    fun divide(a: Double, b: Double): Double {
        if (b == 0.0) {
            throw ArithmeticException("División por cero")
        }
        return a / b
    }

    fun power(base: Double, exponent: Double): Double = base.pow(exponent)

    fun evaluateExpression(expression: String): Double {
        val cleanExpression = expression.trim()

        return when {
            "+" in cleanExpression -> {
                val parts = cleanExpression.split("+")
                if (parts.size == 2) {
                    add(parts[0].trim().toDouble(), parts[1].trim().toDouble())
                } else throw IllegalArgumentException("Expresión inválida")
            }

            "−" in cleanExpression -> {
                val parts = cleanExpression.split("−")
                if (parts.size == 2) {
                    subtract(parts[0].trim().toDouble(), parts[1].trim().toDouble())
                } else throw IllegalArgumentException("Expresión inválida")
            }

            "×" in cleanExpression -> {
                val parts = cleanExpression.split("×")
                if (parts.size == 2) {
                    multiply(parts[0].trim().toDouble(), parts[1].trim().toDouble())
                } else throw IllegalArgumentException("Expresión inválida")
            }

            "÷" in cleanExpression -> {
                val parts = cleanExpression.split("÷")
                if (parts.size == 2) {
                    divide(parts[0].trim().toDouble(), parts[1].trim().toDouble())
                } else throw IllegalArgumentException("Expresión inválida")
            }

            "^" in cleanExpression -> {
                val parts = cleanExpression.split("^")
                if (parts.size == 2) {
                    power(parts[0].trim().toDouble(), parts[1].trim().toDouble())
                } else throw IllegalArgumentException("Expresión inválida")
            }

            else -> {
                cleanExpression.toDouble()
            }
        }
    }

    // FUNCIÓN CLAVE: Calcular Y guardar en historial
    fun calculateAndSave(expression: String): Double {
        val result = evaluateExpression(expression)
        val operation = Operation(expression, result)
        history.addOperation(operation)

        // Debug: Verificar que se guardó
        println("🔍 Operación guardada: $expression = $result")
        println("🔍 Total en historial: ${history.getHistorySize()}")

        return result
    }

    fun getHistory(): List<Operation> = history.getHistory()

    fun clearHistory() = history.clearHistory()

    fun getHistorySize(): Int = history.getHistorySize()
}
