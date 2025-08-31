package com.example.core.network

import retrofit2.http.GET
import retrofit2.http.Query

interface PexelsApiService {

    // Get curated videos
    @GET("videos/popular")
    suspend fun getPopularVideos(
        @Query("page") page: Int,
        @Query("per_page") perPage: Int
    ): VideoResponseDto

    // Search videos
    @GET("videos/search")
    suspend fun searchVideos(
        @Query("query") query: String,
        @Query("page") page: Int,
        @Query("per_page") perPage: Int
    ): VideoResponseDto
}