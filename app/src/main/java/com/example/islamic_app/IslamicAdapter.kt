package com.example.islamic_app

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class IslamicAdapter(
    val list : List<AlsalahItem>,
    val onItemClick: (AlsalahItem) -> Unit
    ) : RecyclerView.Adapter<IslamicAdapter.ViewHolder>() {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): com.example.islamic_app.IslamicAdapter.ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.items , parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        val currentItem = list[position]
//        holder.imageView.setImageResource(currentItem.imageRes)
//        holder.nameTextView.text = currentItem.name
        holder.nameTextView.text = "${currentItem.name} : ${currentItem.time}"

        holder.itemView.setOnClickListener {
            (currentItem)
        }
    }

    override fun getItemCount(): Int {
        return list.size
    }


    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
//        val imageView = itemView.findViewById<ImageView>(R.id.imageView)
        val nameTextView = itemView.findViewById<TextView>(R.id.textView)
    }
}