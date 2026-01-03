package ad.cfp.studyhub.ui.fragments.note

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import ad.cfp.studyhub.data.NoteItem
import ad.cfp.studyhub.databinding.FragmentNoteBinding
import androidx.recyclerview.widget.LinearLayoutManager

class NoteFragment : Fragment() {
    private val items = mutableListOf<NoteItem>()
    private var _binding: FragmentNoteBinding? = null
    private val binding: FragmentNoteBinding get() = _binding!!

    private lateinit var notesAdapter: NotesAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentNoteBinding.inflate(inflater, container, false)
        repeat(6) { i ->
            val note = NoteItem(
                id = i.toLong(),
                titol = "Apunt ${i + 1}",
                resum = "Resum de l’apunt ${i + 1}.",
                etiqueta = if (i % 2 == 0) "Android" else "Kotlin",
                favorit = false
            )
            items.add(note)
        }
        notesAdapter = NotesAdapter(items)
        return binding.root
    }


    override fun onStart() {
        super.onStart()
        binding.rvNotes.apply {
            adapter = notesAdapter
            layoutManager = LinearLayoutManager(requireContext())
        }

        notesAdapter.submitList(items.toMutableList())

        val isEmpty = items.isEmpty()
        binding.emptyState.root.visibility = if (isEmpty) View.VISIBLE else View.GONE
        binding.rvNotes.visibility = if (isEmpty) View.GONE else View.VISIBLE

    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}