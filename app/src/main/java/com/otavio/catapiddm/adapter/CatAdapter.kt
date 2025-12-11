package com.otavio.catapiddm.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.otavio.catapiddm.data.model.CatImage
import com.otavio.catapiddm.databinding.ItemCatBinding

class CatAdapter(
    private val list: List<CatImage>,
    private val onClick: (CatImage) -> Unit
) : RecyclerView.Adapter<CatAdapter.ViewHolder>() {

    inner class ViewHolder(val b: ItemCatBinding)
        : RecyclerView.ViewHolder(b.root) {
        fun bind(item: CatImage) {
            b.imgCat.load(item.url)
            b.root.setOnClickListener { onClick(item) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        ViewHolder(
            ItemCatBinding.inflate(
                LayoutInflater.from(parent.context), parent, false
            )
        )

    override fun getItemCount() = list.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(list[position])
    }
}
