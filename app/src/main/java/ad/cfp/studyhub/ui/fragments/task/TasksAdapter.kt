package ad.cfp.studyhub.ui.fragments.task

import ad.cfp.studyhub.R
import ad.cfp.studyhub.data.TaskItem
import ad.cfp.studyhub.databinding.ItemTaskBinding
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView

class TasksAdapter(val items: MutableList<TaskItem>) :
    RecyclerView.Adapter<TasksAdapter.TaskViewHolder>() {

    fun submitList(newItems: List<TaskItem>) {
        items.clear()
        items.addAll(newItems)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        return TaskViewHolder.crear(parent)
    }

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    class TaskViewHolder(
        private val binding: ItemTaskBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        companion object {
            fun crear(parent: ViewGroup): TaskViewHolder {
                val inflater = LayoutInflater.from(parent.context)
                val binding =
                    ItemTaskBinding.inflate(inflater, parent, false)
                return TaskViewHolder(binding)
            }
        }

        fun bind(item: TaskItem) {
            binding.tvTitle.text = item.titol
            binding.tvSubtitle.text = item.descripcio
            binding.tvDueDate.text = item.dataLimit
            binding.chipPriority.text = item.prioritat

            // Evita triggers al reciclar
            binding.cbDone.setOnCheckedChangeListener(null)
            binding.cbDone.isChecked = item.fet


            binding.btnFavorite.setImageResource(
                if (item.favorit) R.drawable.ic_star_filled else R.drawable.ic_star_outline
            )

        }
    }
}