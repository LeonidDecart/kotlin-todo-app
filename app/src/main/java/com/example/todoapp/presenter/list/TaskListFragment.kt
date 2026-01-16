package com.example.todoapp.presenter.list

import android.content.Context
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.todoapp.R
import com.example.todoapp.databinding.FragmentTaskListBinding
import com.example.todoapp.di.ViewModelFactory
import com.example.todoapp.di.appComponent
import dev.androidbroadcast.vbpd.viewBinding
import javax.inject.Inject

class TaskListFragment : Fragment(R.layout.fragment_task_list) {
    
    private val binding: FragmentTaskListBinding by viewBinding(FragmentTaskListBinding::bind)
    
    @Inject
    lateinit var viewModelFactory: ViewModelFactory
    
    private val viewModel: TaskListViewModel by viewModels { viewModelFactory }
    
    private val adapter = TaskAdapter { task ->
        val action = TaskListFragmentDirections
            .actionTaskListFragmentToEditTaskFragment(task.id)
        findNavController().navigate(action)
    }
    
    override fun onAttach(context: Context) {
        super.onAttach(context)
        context.appComponent.inject(this)
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        binding.recyclerView.adapter = adapter
        
        viewModel.tasks.observe(viewLifecycleOwner) { tasks ->
            adapter.submitList(tasks)
        }
        
        binding.fabAddTask.setOnClickListener {
            val action = TaskListFragmentDirections
                .actionTaskListFragmentToCreateTaskFragment()
            findNavController().navigate(action)
        }
    }
}
