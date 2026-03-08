package com.example.islamic_app.presentation.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.islamic_app.R
import com.example.islamic_app.model.AlsalahItem

class AlsalahAdapter(
    val list : List<AlsalahItem>,
    val onItemClick: (AlsalahItem) -> Unit
    ) : RecyclerView.Adapter<AlsalahAdapter.ViewHolder>() {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.alsalah_items , parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        val currentItem = list[position]
        holder.textView.text = "${currentItem.name} : ${currentItem.time}"
        holder.imageView.setImageResource(R.drawable.mosque)
    }

    override fun getItemCount(): Int {
        return list.size
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val textView = itemView.findViewById<TextView>(R.id.textView)
        val imageView = itemView.findViewById<ImageView>(R.id.imageView)
    }
}
