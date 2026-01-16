package com.example.todoapp.presenter.create

import android.content.Context
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.todoapp.R
import com.example.todoapp.databinding.FragmentCreateTaskBinding
import com.example.todoapp.di.ViewModelFactory
import com.example.todoapp.di.appComponent
import dev.androidbroadcast.vbpd.viewBinding
import javax.inject.Inject

class CreateTaskFragment : Fragment(R.layout.fragment_create_task) {
    
    private val binding: FragmentCreateTaskBinding by viewBinding(FragmentCreateTaskBinding::bind)
    
    @Inject
    lateinit var viewModelFactory: ViewModelFactory
    
    private val viewModel: CreateTaskViewModel by viewModels { viewModelFactory }
    
    override fun onAttach(context: Context) {
        super.onAttach(context)
        context.appComponent.inject(this)
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        viewModel.taskCreated.observe(viewLifecycleOwner) { created ->
            if (created) {
                findNavController().popBackStack()
            }
        }
        
        binding.btnSave.setOnClickListener {
            val title = binding.etTitle.text.toString()
            val description = binding.etDescription.text.toString()
            viewModel.createTask(title, description)
        }
    }
}
