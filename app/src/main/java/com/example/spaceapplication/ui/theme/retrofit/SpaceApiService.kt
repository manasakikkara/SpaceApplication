package com.example.spaceapplication.ui.theme.retrofit

import retrofit2.http.GET
import retrofit2.http.Query

interface SpaceApiService {

    @GET("v3/launches")
    suspend fun getSpaceItemsList(@Query("page") page:Int,@Query("limit") limit:Int): List<SpaceItem>

}