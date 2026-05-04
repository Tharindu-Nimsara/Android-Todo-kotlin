package com.example.test

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.test.databinding.ItemTodoBinding

class TodoAdapter(
    private val onToggle: (Long) -> Unit,
    private val onDelete: (Long) -> Unit
) : ListAdapter<Todo, TodoAdapter.ViewHolder>(DiffCallback) {

    inner class ViewHolder(private val binding: ItemTodoBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(todo: Todo) {
            binding.textTitle.text = todo.title
            binding.textTitle.paintFlags = if (todo.isDone)
                binding.textTitle.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
            else
                binding.textTitle.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()

            binding.checkboxDone.setOnCheckedChangeListener(null)
            binding.checkboxDone.isChecked = todo.isDone
            binding.checkboxDone.setOnCheckedChangeListener { _, _ -> onToggle(todo.id) }
            binding.buttonDelete.setOnClickListener { onDelete(todo.id) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemTodoBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    companion object DiffCallback : DiffUtil.ItemCallback<Todo>() {
        override fun areItemsTheSame(oldItem: Todo, newItem: Todo) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Todo, newItem: Todo) = oldItem == newItem
    }
}
