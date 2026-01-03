package ad.cfp.studyhub.ui.fragments.exam

import ad.cfp.studyhub.R
import ad.cfp.studyhub.data.ExamItem
import ad.cfp.studyhub.databinding.ItemExamBinding
import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView

class ExamsAdapter(val items: MutableList<ExamItem>) :
    RecyclerView.Adapter<ExamsAdapter.ExamViewHolder>() {

    fun submitList(newItems: List<ExamItem>) {
        items.clear()
        items.addAll(newItems)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ExamViewHolder {
        return ExamViewHolder.crear(parent)
    }

    override fun onBindViewHolder(holder: ExamViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    class ExamViewHolder(
        private val binding: ItemExamBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        companion object {
            fun crear(parent: ViewGroup): ExamViewHolder {
                val inflater = LayoutInflater.from(parent.context)
                val binding = ItemExamBinding.inflate(inflater, parent, false)
                return ExamViewHolder(binding)
            }
        }

        fun bind(item: ExamItem) {
            binding.tvSubject.text = item.assignatura
            binding.tvDate.text = item.data
            binding.tvLocation.text = item.lloc
            binding.swReady.isChecked = item.preparat
            binding.btnFavorite.setImageResource(
                if (item.favorit) R.drawable.ic_star_filled else R.drawable.ic_star_outline
            )
        }
    }
}