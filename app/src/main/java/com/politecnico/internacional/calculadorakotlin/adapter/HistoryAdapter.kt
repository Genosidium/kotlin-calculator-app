package com.politecnico.internacional.calculadorakotlin.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.politecnico.internacional.calculadorakotlin.databinding.ItemHistoryBinding
import com.politecnico.internacional.calculadorakotlin.model.Operation

class HistoryAdapter : RecyclerView.Adapter<HistoryAdapter.HistoryViewHolder>() {

    private var operations = listOf<Operation>()

    fun updateHistory(newOperations: List<Operation>) {
        operations = newOperations
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HistoryViewHolder {
        val binding = ItemHistoryBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return HistoryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: HistoryViewHolder, position: Int) {
        holder.bind(operations[position], position + 1)
    }

    override fun getItemCount(): Int = operations.size

    class HistoryViewHolder(private val binding: ItemHistoryBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(operation: Operation, position: Int) {
            binding.apply {
                tvPosition.text = "#$position"
                tvExpression.text = operation.expression
                tvResult.text = operation.getFormattedResult()
                tvTime.text = operation.getFormattedTime()
                tvDate.text = operation.getFormattedDate()
            }
        }
    }
}

