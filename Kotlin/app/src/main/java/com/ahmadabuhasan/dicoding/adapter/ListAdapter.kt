package com.ahmadabuhasan.dicoding.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.ahmadabuhasan.dicoding.databinding.ItemRowLanguageBinding
import com.ahmadabuhasan.dicoding.model.Language
import com.bumptech.glide.Glide

class ListAdapter(
    private val languages: List<Language>,
    private val onLanguageClick: (Language) -> Unit
) : RecyclerView.Adapter<ListAdapter.LanguageViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LanguageViewHolder {
        val binding = ItemRowLanguageBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return LanguageViewHolder(binding)
    }

    override fun onBindViewHolder(holder: LanguageViewHolder, position: Int) {
        holder.bind(languages[position], onLanguageClick)
    }

    override fun getItemCount(): Int = languages.size

    class LanguageViewHolder(
        private val binding: ItemRowLanguageBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(language: Language, onLanguageClick: (Language) -> Unit) {
            binding.tvItemName.text = language.name
            binding.tvItemDetail.text = language.description
            binding.root.setOnClickListener { onLanguageClick(language) }

            Glide.with(binding.imgItemPhoto)
                .load(language.imageResId)
                .into(binding.imgItemPhoto)
        }
    }
}
