package com.priyanshu.taskmanager

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.priyanshu.taskmanager.databinding.FragmentAddTaskBinding
import kotlinx.coroutines.launch

class AddTaskFragment : Fragment() {
    private lateinit var binding: FragmentAddTaskBinding
    private var editTask: Task? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentAddTaskBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val dao = (requireActivity() as MainActivity).db.taskDao()
        val taskId = arguments?.getInt("task_id", -1) ?: -1

        if (taskId != -1) {
            binding.btnSave.text = "Update Task"
            viewLifecycleOwner.lifecycleScope.launch {
                val task = dao.getTaskById(taskId) ?: return@launch
                editTask = task
                binding.etTitle.setText(task.title)
                binding.etDescription.setText(task.description)

                when (task.priority) {
                    "High" -> binding.rgPriority.check(R.id.rbHigh)
                    "Medium" -> binding.rgPriority.check(R.id.rbMedium)
                    else -> binding.rgPriority.check(R.id.rbLow)
                }

                when (task.color) {
                    "#E53935" -> binding.rgColor.check(R.id.rcRed)
                    "#FB8C00" -> binding.rgColor.check(R.id.rcOrange)
                    "#43A047" -> binding.rgColor.check(R.id.rcGreen)
                    "#1E88E5" -> binding.rgColor.check(R.id.rcBlue)
                    else -> binding.rgColor.check(R.id.rcPurple)
                }
            }
        }

        binding.btnSave.setOnClickListener {
            if (taskId != -1 && editTask == null) return@setOnClickListener

            val title = binding.etTitle.text.toString().trim()
            if (title.isEmpty()) {
                binding.etTitle.error = "Title likho"
                return@setOnClickListener
            }
            val description = binding.etDescription.text.toString().trim()

            val priority = when (binding.rgPriority.checkedRadioButtonId) {
                R.id.rbHigh -> "High"
                R.id.rbMedium -> "Medium"
                else -> "Low"
            }

            val color = when (binding.rgColor.checkedRadioButtonId) {
                R.id.rcRed -> "#E53935"
                R.id.rcOrange -> "#FB8C00"
                R.id.rcGreen -> "#43A047"
                R.id.rcBlue -> "#1E88E5"
                else -> "#8E24AA"
            }

            viewLifecycleOwner.lifecycleScope.launch {
                val old = editTask
                if (old == null) {
                    dao.insertTask(
                        Task(title = title, description = description, priority = priority, color = color)
                    )
                } else {
                    dao.updateTask(
                        old.copy(title = title, description = description, priority = priority, color = color)
                    )
                }
                parentFragmentManager.popBackStack()
            }
        }
    }
}