package com.example.islamic_app

object AlsalahData {
    val alsalah = mutableListOf<AlsalahItem>()
    init {
        alsalah.add(AlsalahItem("الفجر", "05:00"))
        alsalah.add(AlsalahItem("الظهر", "12:00"))
        alsalah.add(AlsalahItem("العصر", "15:00"))
        alsalah.add(AlsalahItem("المغرب", "18:00"))
        alsalah.add(AlsalahItem("العشاء", "20:00"))

    }
}