package com.example.islamic_app.presentation.fragments

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.islamic_app.R
import com.example.islamic_app.presentation.adapter.MorningAdapter
import com.example.islamic_app.data.MorningAzkarData

class MorningFragment : Fragment(R.layout.fragment_morning) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recycler = view.findViewById<RecyclerView>(R.id.recycler)

        recycler.layoutManager = LinearLayoutManager(requireContext())
        recycler.adapter = MorningAdapter(MorningAzkarData.azkar)
    }
}