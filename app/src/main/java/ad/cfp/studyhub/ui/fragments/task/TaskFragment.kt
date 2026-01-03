package ad.cfp.studyhub.ui.fragments.tasks

import ad.cfp.studyhub.data.TaskItem
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import ad.cfp.studyhub.databinding.FragmentTaskBinding
import ad.cfp.studyhub.ui.fragments.task.AddTaskDialogFragment
import ad.cfp.studyhub.ui.fragments.task.TasksAdapter

class TasksFragment : Fragment() {

    private val tasks = mutableListOf<TaskItem>()
    private var _binding: FragmentTaskBinding? = null
    private val binding: FragmentTaskBinding get() = _binding!!

    private lateinit var tasksAdapter: TasksAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTaskBinding.inflate(inflater, container, false)
        tasksAdapter = TasksAdapter(tasks)
        return binding.root
    }


    override fun onStart() {
        super.onStart()
        binding.rvTasks.adapter = tasksAdapter

        binding.fabAddTask.setOnClickListener {
            AddTaskDialogFragment(
                onTaskAdded = { titol, descripcio, dataLimit, prioritat ->
                }
            ).show(childFragmentManager, "add_task_dialog")
        }

        val isEmpty = tasks.isEmpty()
        binding.emptyState.root.visibility = if (isEmpty) View.VISIBLE else View.GONE
        binding.rvTasks.visibility = if (isEmpty) View.GONE else View.VISIBLE

    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}