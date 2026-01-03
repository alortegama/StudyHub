package ad.cfp.studyhub.ui.fragments.exam

import ad.cfp.studyhub.data.ExamItem
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import ad.cfp.studyhub.databinding.FragmentExamBinding
import android.util.Log
import androidx.recyclerview.widget.LinearLayoutManager

class ExamFragment : Fragment() {
    private val exams = mutableListOf<ExamItem>()
    private var _binding: FragmentExamBinding? = null
    private val binding: FragmentExamBinding get() = _binding!!

    private lateinit var examAdapter: ExamsAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentExamBinding.inflate(inflater, container, false)
        repeat(6) { i ->
            val exam = ExamItem(
                id = i.toLong(),
                assignatura = if (i % 2 == 0) "M03" else "M08",
                data = "2026-02-${5 + i}",
                lloc = if (i % 2 == 0) "Aula 2.1" else "Aula 1.3",
                preparat = i % 3 == 0,
                favorit = false
            )
            exams.add(exam)
        }
        examAdapter = ExamsAdapter(exams)
        return binding.root
    }


    override fun onStart() {
        super.onStart()
        binding.rvExams.apply {
            adapter = examAdapter
            layoutManager = LinearLayoutManager(requireContext())
        }
        examAdapter.submitList(exams.toMutableList())

        val isEmpty = exams.isEmpty()
        binding.emptyState.root.visibility = if (isEmpty) View.VISIBLE else View.GONE
        binding.rvExams.visibility = if (isEmpty) View.GONE else View.VISIBLE

    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}