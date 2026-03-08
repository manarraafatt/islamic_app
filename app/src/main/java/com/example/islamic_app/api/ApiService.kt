package com.example.islamic_app.api

import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("v1/timings")
    suspend fun getTimings(
        @Query("latitude") lat: Double,
        @Query("longitude") lng: Double,
        @Query("method") method: Int = 2
    ): PrayerTimesResponse
}

data class PrayerTimesResponse(
    val data: PrayerData
)

data class PrayerData(
    val timings: Timings
)

data class Timings(
    val Fajr: String,
    val Dhuhr: String,
    val Asr: String,
    val Maghrib: String,
    val Isha: String
)
