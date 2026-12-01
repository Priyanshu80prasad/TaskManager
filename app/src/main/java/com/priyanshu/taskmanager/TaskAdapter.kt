package com.priyanshu.taskmanager

import android.graphics.Color
import android.graphics.Paint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TaskAdapter(
    private var tasks: List<Task>,
    private val onClick: (Task) -> Unit
) : RecyclerView.Adapter<TaskAdapter.TaskViewHolder>() {

    class TaskViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val colorStrip: View = view.findViewById(R.id.colourStrip)
        val tvTitle: TextView = view.findViewById(R.id.tvTitle)
        val tvDescription: TextView = view.findViewById(R.id.tvDescription)
        val tvPriority: TextView = view.findViewById(R.id.tvPriority)
        val tvStatus: TextView = view.findViewById(R.id.tvStatus)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_task, parent, false)
        return TaskViewHolder(view)
    }

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        val task = tasks[position]

        holder.tvTitle.text = task.title
        holder.tvDescription.text = task.description
        holder.tvDescription.visibility = if (task.description.isEmpty()) View.GONE else View.VISIBLE
        holder.tvPriority.text = "Priority: ${task.priority}"
        holder.colorStrip.setBackgroundColor(Color.parseColor(task.color))

        if (task.done) {
            holder.tvStatus.text = "Completed"
            holder.tvStatus.setTextColor(Color.parseColor("#43A047"))
            holder.tvTitle.paintFlags = holder.tvTitle.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
        } else {
            holder.tvStatus.text = "Pending"
            holder.tvStatus.setTextColor(Color.parseColor("#FB8C00"))
            holder.tvTitle.paintFlags = holder.tvTitle.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
        }

        holder.itemView.setOnClickListener { onClick(task) }
    }

    fun dataSet(newTask: List<Task>) {
        tasks = newTask
        notifyDataSetChanged()
    }

    override fun getItemCount(): Int {
        return tasks.size
    }
}