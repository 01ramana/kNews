package com.ramana.knews.Repository

import com.ramana.knews.ApiService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class NewsRepository{
    fun getTopHeadlines(country: String, apiKey: String) =
        RetrofitInstance.api.getTopHeadlines(country, apiKey)
}

object RetrofitInstance{
    private const val BASE_URL = "https://newsapi.org/v2/"

    val api: ApiService by lazy {

        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}