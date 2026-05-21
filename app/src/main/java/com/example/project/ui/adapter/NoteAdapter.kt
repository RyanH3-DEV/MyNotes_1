package com.example.project.ui.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.project.databinding.ItemNoteBinding
import com.example.project.model.Note

class NoteAdapter(
    private val onNoteClick: (Note) -> Unit,
    private val onFavoriteClick: (Note) -> Unit
) : ListAdapter<Note, NoteAdapter.NoteViewHolder>(NoteComparator()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoteViewHolder {
        val binding = ItemNoteBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return NoteViewHolder(binding)
    }

    override fun onBindViewHolder(holder: NoteViewHolder, position: Int) {
        val current = getItem(position)
        holder.bind(current)

        holder.itemView.setOnClickListener {
            onNoteClick(current)
        }

        holder.binding.imageFavorite.setOnClickListener {
            onFavoriteClick(current)
        }
    }

    class NoteViewHolder(val binding: ItemNoteBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(note: Note) {
            binding.textTitle.text = note.title
            binding.textModule.text = note.module
            binding.textContent.text = note.content
            binding.textDate.text = note.createdAt

            // J'affiche le texte de la catégorie
            binding.textCategoryTag.text = note.category

            // Je définis la couleur de l'étiquette selon la catégorie
            val color = when (note.category) {
                "Travail" -> "#2196F3"   // Bleu
                "Personnel" -> "#4CAF50" // Vert
                "Études" -> "#FF9800"    // Orange
                else -> "#9E9E9E"        // Gris (Général)
            }

            // J'utilise mutate() pour que le changement de couleur soit unique à cette ligne
            binding.textCategoryTag.background.mutate().setTint(Color.parseColor(color))

            // Je gère l'affichage de l'étoile
            if (note.isFavorite) {
                binding.imageFavorite.setImageResource(android.R.drawable.btn_star_big_on)
            } else {
                binding.imageFavorite.setImageResource(android.R.drawable.btn_star_big_off)
            }
        }
    }

    class NoteComparator : DiffUtil.ItemCallback<Note>() {
        override fun areItemsTheSame(oldItem: Note, newItem: Note): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Note, newItem: Note): Boolean {
            return oldItem == newItem
        }
    }
}