package com.example.islamic_app.model

data class Zekr(

    var text: String,
    val originalCount: Int,
    var count: Int = originalCount

)