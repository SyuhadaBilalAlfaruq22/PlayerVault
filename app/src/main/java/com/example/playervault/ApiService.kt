package com.example.playervault

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("searchplayers.php")
    suspend fun searchPlayers(@Query("t") teamName: String): PlayerResponse

    @GET("searchplayers.php")
    suspend fun searchPlayerByName(@Query("p") playerName: String): PlayerResponse

    companion object {
        private const val BASE_URL = "https://www.thesportsdb.com/api/v1/json/3/"

        fun create(): ApiService {
            return Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(ApiService::class.java)
        }
    }
}
