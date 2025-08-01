package com.politecnico.internacional.calculadorakotlin.model

class OperationHistory {
    private val operations = mutableListOf<Operation>()
    private val maxSize = 30

    fun addOperation(operation: Operation) {
        if (operations.size >= maxSize) {
            operations.removeAt(0) // Remover la operación más antigua
        }
        operations.add(operation)
    }

    fun getHistory(): List<Operation> {
        return operations.toList().reversed() // Más recientes primero
    }

    fun clearHistory() {
        operations.clear()
    }

    fun getHistorySize(): Int {
        return operations.size
    }

    fun isEmpty(): Boolean {
        return operations.isEmpty()
    }
}
