package com.priyanshu.taskmanager

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.priyanshu.taskmanager.databinding.FragmentTaskDetailBinding
import kotlinx.coroutines.launch

class TaskDetailFragment : Fragment() {
    private lateinit var binding: FragmentTaskDetailBinding
    private var task: Task? = null
    private var taskId = -1

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentTaskDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        taskId = requireArguments().getInt("task_id")

        binding.btnToggle.setOnClickListener { toggleStatus() }

        binding.btnEdit.setOnClickListener {
            val fragment = AddTaskFragment()
            fragment.arguments = bundleOf("task_id" to taskId)
            (requireActivity() as MainActivity).openFragment(fragment, true)
        }

        binding.btnDelete.setOnClickListener { confirmDelete() }
    }

    override fun onResume() {
        super.onResume()
        loadTask()
    }

    private fun loadTask() {
        viewLifecycleOwner.lifecycleScope.launch {
            val dao = (requireActivity() as MainActivity).db.taskDao()
            val t = dao.getTaskById(taskId) ?: return@launch
            task = t

            binding.colorBar.setBackgroundColor(Color.parseColor(t.color))
            binding.tvTitle.text = t.title
            binding.tvDescription.text =
                if (t.description.isEmpty()) "Description Pending" else t.description
            binding.tvPriority.text = "Priority: ${t.priority}"

            if (t.done) {
                binding.tvStatus.text = "Status: Completed"
                binding.tvStatus.setTextColor(Color.parseColor("#43A047"))
                binding.btnToggle.text = "Mark as Pending"
            } else {
                binding.tvStatus.text = "Status: Pending"
                binding.tvStatus.setTextColor(Color.parseColor("#FB8C00"))
                binding.btnToggle.text = "Mark as Completed"
            }
        }
    }

    private fun toggleStatus() {
        val t = task ?: return
        viewLifecycleOwner.lifecycleScope.launch {
            val dao = (requireActivity() as MainActivity).db.taskDao()
            dao.updateTask(t.copy(done = !t.done))
            loadTask()
        }
    }

    private fun confirmDelete() {
        val t = task ?: return
        AlertDialog.Builder(requireContext())
            .setTitle("Delete Task")
            .setMessage("\"${t.title}\" delete confirm")
            .setPositiveButton("Yes") { _, _ ->
                viewLifecycleOwner.lifecycleScope.launch {
                    val dao = (requireActivity() as MainActivity).db.taskDao()
                    dao.deleteTask(t)
                    parentFragmentManager.popBackStack()
                }
            }
            .setNegativeButton("No", null)
            .show()
    }
}