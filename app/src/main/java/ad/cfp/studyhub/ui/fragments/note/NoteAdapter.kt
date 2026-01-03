package ad.cfp.studyhub.ui.fragments.note

import ad.cfp.studyhub.R
import ad.cfp.studyhub.data.NoteItem
import ad.cfp.studyhub.databinding.ItemNoteBinding
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView

class NotesAdapter(val items: MutableList<NoteItem>) :
    RecyclerView.Adapter<NotesAdapter.NoteViewHolder>() {

    fun submitList(newItems: List<NoteItem>) {
        items.clear()
        items.addAll(newItems)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoteViewHolder {
        return NoteViewHolder.crear(parent)
    }

    override fun onBindViewHolder(holder: NoteViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    class NoteViewHolder(
        private val binding: ItemNoteBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        companion object {
            fun crear(parent: ViewGroup): NoteViewHolder {
                val inflater = LayoutInflater.from(parent.context)
                val binding = ItemNoteBinding.inflate(inflater, parent, false)
                return NoteViewHolder(binding)
            }
        }

        fun bind(item: NoteItem) {
            binding.tvTitle.text = item.titol
            binding.tvSummary.text = item.resum
            binding.chipTag.text = item.etiqueta

            binding.btnFavorite.setImageResource(
                if (item.favorit) R.drawable.ic_star_filled else R.drawable.ic_star_outline
            )
        }
    }
}