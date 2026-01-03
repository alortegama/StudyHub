package ad.cfp.studyhub.ui.fragments.task

import android.app.Dialog
import android.os.Bundle
import androidx.fragment.app.DialogFragment
import ad.cfp.studyhub.databinding.DialogAddTaskBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class AddTaskDialogFragment(
    private val onTaskAdded: (titol: String, descripcio: String, dataLimit: String, prioritat: String) -> Unit
) : DialogFragment() {

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val binding = DialogAddTaskBinding.inflate(layoutInflater)

        return MaterialAlertDialogBuilder(requireContext())
            .setTitle("Afegir tasca")
            .setView(binding.root)
            .setNegativeButton("Cancel·lar") { _, _ -> dismiss() }
            .setPositiveButton("Afegir") { _, _ ->
                val titol = binding.etTitle.text?.toString()?.trim().orEmpty()
                val descripcio = binding.etDescription.text?.toString()?.trim().orEmpty()
                val dataLimit = binding.etDueDate.text?.toString()?.trim().orEmpty()
                val prioritat = binding.etPriority.text?.toString()?.trim().orEmpty()

                // Validació mínima (títol obligatori)
                if (titol.isNotBlank()) {
                    onTaskAdded(titol, descripcio, dataLimit, prioritat)
                }
            }
            .create()
    }
}