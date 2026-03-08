package com.example.islamic_app.presentation.fragments

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.islamic_app.R
import com.example.islamic_app.presentation.TasbeehActivity
import com.example.islamic_app.presentation.adapter.IslamicAdapter
import com.example.islamic_app.data.IslamicData

class AzkarFragment : Fragment(R.layout.fragment_azkar) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recycler = view.findViewById<RecyclerView>(R.id.recycler)

        recycler.layoutManager = LinearLayoutManager(requireContext())
        recycler.adapter = IslamicAdapter(IslamicData.azkar){
            try {
                val intent = Intent(requireContext(), TasbeehActivity::class.java)
                intent.putExtra("zekr", it.name)
                startActivity(intent)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}