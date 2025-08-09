package com.example.retrofitkotlin

import retrofit2.Call
import retrofit2.http.GET

interface ApiInterface {

    @GET("gimme") // Api Url end point
    fun getData() :Call<responseDataClass>
}