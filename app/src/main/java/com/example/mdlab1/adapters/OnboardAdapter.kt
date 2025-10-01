package com.example.mdlab1.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.mdlab1.databinding.ItemOnboardBinding
import com.example.mdlab1.models.OnboardPage

class OnboardAdapter(private val pages: List<OnboardPage>) :
    RecyclerView.Adapter<OnboardAdapter.VH>() {

    inner class VH(val binding: ItemOnboardBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemOnboardBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(binding)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val p = pages[position]
        holder.binding.ivImage.setImageResource(p.imageRes)
        holder.binding.tvTitle.text = p.title
        holder.binding.tvSubtitle.text = p.subtitle
    }

    override fun getItemCount(): Int = pages.size
}