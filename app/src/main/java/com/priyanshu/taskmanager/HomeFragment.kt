package com.priyanshu.taskmanager

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.priyanshu.taskmanager.databinding.FragmentHomeBinding
import kotlinx.coroutines.launch

class HomeFragment : Fragment() {
    private lateinit var binding: FragmentHomeBinding
    private lateinit var adapter: TaskAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = TaskAdapter(emptyList()) { task ->
            val fragment = TaskDetailFragment()
            fragment.arguments = bundleOf("task_id" to task.id)
            (requireActivity() as MainActivity).openFragment(fragment, true)
        }
        binding.task.layoutManager = LinearLayoutManager(requireContext())
        binding.task.adapter = adapter

        binding.fabAdd.setOnClickListener {
            (requireActivity() as MainActivity).openFragment(AddTaskFragment(), true)
        }
    }

    override fun onResume() {
        super.onResume()
        loadTask()
    }

    private fun loadTask() {
        viewLifecycleOwner.lifecycleScope.launch {
            val dao = (requireActivity() as MainActivity).db.taskDao()
            val tasks = dao.getAllTask()
            adapter.dataSet(tasks)
            binding.tvEmpty.visibility = if (tasks.isEmpty()) View.VISIBLE else View.GONE
        }
    }
}