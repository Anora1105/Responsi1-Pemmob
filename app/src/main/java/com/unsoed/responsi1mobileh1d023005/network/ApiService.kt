package com.unsoed.responsi1mobileh1d023005.network

import TeamResponse
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Path

const val BASE_URL = "https://api.football-data.org/v4/"

interface ApiService {

    @GET("teams/{id}")
    suspend fun getTeamInfo(
        @Path("id") teamId: Int,
        @Header("X-Auth-Token") token: String
    ): TeamResponse
}