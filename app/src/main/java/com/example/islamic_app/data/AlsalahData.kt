package com.example.islamic_app.data

import com.example.islamic_app.R
import com.example.islamic_app.model.AlsalahItem

object AlsalahData {
    val alsalah = mutableListOf<AlsalahItem>()
    init {
        alsalah.add(AlsalahItem("الفجر", "04:48", R.drawable.mosque))
        alsalah.add(AlsalahItem("الظهر", "12:06",R.drawable.mosque))
        alsalah.add(AlsalahItem("العصر", "03:027",R.drawable.mosque))
        alsalah.add(AlsalahItem("المغرب", "05:58",R.drawable.mosque))
        alsalah.add(AlsalahItem("العشاء", "07:15",R.drawable.mosque))
    }
}