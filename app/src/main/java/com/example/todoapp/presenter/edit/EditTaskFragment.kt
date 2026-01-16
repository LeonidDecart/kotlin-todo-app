package com.example.todoapp.presenter.edit

import android.content.Context
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.todoapp.R
import com.example.todoapp.data.model.TaskStatus
import com.example.todoapp.databinding.FragmentEditTaskBinding
import com.example.todoapp.di.ViewModelFactory
import com.example.todoapp.di.appComponent
import dev.androidbroadcast.vbpd.viewBinding
import javax.inject.Inject

class EditTaskFragment : Fragment(R.layout.fragment_edit_task) {
    
    private val binding: FragmentEditTaskBinding by viewBinding(FragmentEditTaskBinding::bind)
    
    @Inject
    lateinit var viewModelFactory: ViewModelFactory
    
    private val viewModel: EditTaskViewModel by viewModels { viewModelFactory }
    
    private val args: EditTaskFragmentArgs by navArgs()
    
    override fun onAttach(context: Context) {
        super.onAttach(context)
        context.appComponent.inject(this)
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        viewModel.loadTask(args.taskId)
        
        viewModel.task.observe(viewLifecycleOwner) { task ->
            binding.etTitle.setText(task.title)
            binding.etDescription.setText(task.description)
            
            when (task.status) {
                TaskStatus.TODO -> binding.rbTodo.isChecked = true
                TaskStatus.IN_PROGRESS -> binding.rbInProgress.isChecked = true
                TaskStatus.DONE -> binding.rbDone.isChecked = true
            }
        }
        
        viewModel.taskUpdated.observe(viewLifecycleOwner) { updated ->
            if (updated) {
                findNavController().popBackStack()
            }
        }
        
        viewModel.taskDeleted.observe(viewLifecycleOwner) { deleted ->
            if (deleted) {
                findNavController().popBackStack()
            }
        }
        
        binding.btnSave.setOnClickListener {
            val title = binding.etTitle.text.toString()
            val description = binding.etDescription.text.toString()
            val status = when {
                binding.rbTodo.isChecked -> TaskStatus.TODO
                binding.rbInProgress.isChecked -> TaskStatus.IN_PROGRESS
                binding.rbDone.isChecked -> TaskStatus.DONE
                else -> TaskStatus.TODO
            }
            
            viewModel.updateTask(args.taskId, title, description, status)
        }
        
        binding.btnDelete.setOnClickListener {
            viewModel.task.value?.let { task ->
                viewModel.deleteTask(task)
            }
        }
    }
}
