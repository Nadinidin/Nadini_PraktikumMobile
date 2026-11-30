package com.example.nadini_3tib.data.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    // GANTI dengan Project URL dan publishable key milik project latihan.
// Jangan gunakan secret key / service_role key pada aplikasi Android.
    const val BASE_URL = "https://thztkrfvwmyxtefpgcop.supabase.co/rest/v1/"
    const val API_KEY = "sb_publishable_Xh2cyMVSV5jRPuU5oxJe6g_9LJAglME"
    val service: BukuApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(BukuApiService::class.java)
    }
}