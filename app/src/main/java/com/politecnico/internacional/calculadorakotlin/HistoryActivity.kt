package com.politecnico.internacional.calculadorakotlin

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.politecnico.internacional.calculadorakotlin.adapter.HistoryAdapter
import com.politecnico.internacional.calculadorakotlin.viewmodel.CalculatorViewModel

class HistoryActivity : AppCompatActivity() {

    private val viewModel: CalculatorViewModel by viewModels()
    private lateinit var historyAdapter: HistoryAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_history)

        setupRecyclerView()
        setupClickListeners()
        loadHistory()
    }

    private fun setupRecyclerView() {
        historyAdapter = HistoryAdapter()
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewHistory)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = historyAdapter
    }

    private fun setupClickListeners() {
        findViewById<Button>(R.id.btnClearHistory).setOnClickListener {
            showClearHistoryDialog()
        }

        findViewById<Button>(R.id.btnBack).setOnClickListener {
            finish()
        }
    }

    private fun loadHistory() {
        val history = viewModel.getOperationHistory()
        historyAdapter.updateHistory(history)

        val tvEmptyHistory = findViewById<TextView>(R.id.tvEmptyHistory)
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewHistory)
        val tvHistoryCount = findViewById<TextView>(R.id.tvHistoryCount)

        if (history.isEmpty()) {
            tvEmptyHistory.visibility = android.view.View.VISIBLE
            recyclerView.visibility = android.view.View.GONE
        } else {
            tvEmptyHistory.visibility = android.view.View.GONE
            recyclerView.visibility = android.view.View.VISIBLE
        }

        tvHistoryCount.text = "Operaciones guardadas: ${history.size}/30"
    }

    private fun showClearHistoryDialog() {
        AlertDialog.Builder(this)
            .setTitle("Limpiar Historial")
            .setMessage("¿Estás seguro de que quieres eliminar todas las operaciones del historial?")
            .setPositiveButton("Sí") { _, _ ->
                viewModel.clearHistory()
                loadHistory()
                Toast.makeText(this, "Historial limpiado", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }
}
