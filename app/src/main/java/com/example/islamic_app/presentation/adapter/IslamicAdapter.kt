package com.example.islamic_app.presentation.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.islamic_app.R
import com.example.islamic_app.model.IslamicItem

class IslamicAdapter(
    val list : List<IslamicItem>,
    val onItemClick: (IslamicItem) -> Unit
    ) : RecyclerView.Adapter<IslamicAdapter.ViewHolder>() {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.items , parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        val currentItem = list[position]
        holder.nameTextView.text = currentItem.name
        holder.image.setImageResource(currentItem.image)
    }

    override fun getItemCount(): Int {
        return list.size
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val nameTextView = itemView.findViewById<TextView>(R.id.zekr_text)
        val image = itemView.findViewById<ImageView>(R.id.azkar_image)
    }
}