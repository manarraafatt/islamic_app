package com.example.islamic_app.presentation.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import com.example.islamic_app.R
import androidx.recyclerview.widget.RecyclerView
import com.example.islamic_app.model.Zekr

class MorningAdapter(
    private val azkarList: List<Zekr>
) : RecyclerView.Adapter<MorningAdapter.ViewHolder>(){
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_morning_zekr, parent, false)

        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val zekr = azkarList[position]

        holder.text.text = zekr.text
        holder.counter.text = zekr.count.toString()
        holder.counter.setOnClickListener {
            if (zekr.count > 0) {
                zekr.count--
                holder.counter.text = zekr.count.toString()
            } else {
                zekr.count = zekr.originalCount
                holder.counter.text = zekr.count.toString()
            }
        }
    }

    override fun getItemCount(): Int = azkarList.size

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
    val text = itemView.findViewById<TextView>(R.id.zekr_text)
    val counter = itemView.findViewById<TextView>(R.id.counter_circle)
    }
}