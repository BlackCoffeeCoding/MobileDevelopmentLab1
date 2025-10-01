package com.example.mdlab1.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.mdlab1.databinding.ItemCoffeeBinding
import com.example.mdlab1.models.CoffeeItem

class CoffeeAdapter(private val list: List<CoffeeItem>, private val onClick: (CoffeeItem)->Unit) :
    RecyclerView.Adapter<CoffeeAdapter.VH>() {

    inner class VH(val binding: ItemCoffeeBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemCoffeeBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(binding)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = list[position]
        holder.binding.tvName.text = item.name
        holder.binding.tvDesc.text = item.description
        holder.binding.tvPrice.text = item.price
        holder.binding.ivCoffee.setImageResource(item.imageRes)
        holder.binding.root.setOnClickListener { onClick(item) }
    }

    override fun getItemCount(): Int = list.size
}