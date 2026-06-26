package com.example.home.data.remote

import com.example.home.data.remote.dto.MatchesResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

/**
 * Retrofit service for the SportScore API.
 *
 * Base URL: https://sportscore.com/api/
 */
interface SportScoreApi {

    /**
     * GET https://sportscore.com/api/widget/matches/?sport={football}&limit={limit}
     */
    @GET("widget/matches/")
    suspend fun getMatches(
        @Query("sport") sport: String = "football",
        @Query("limit") limit: Int = 10,
    ): MatchesResponseDto

    companion object {
        const val BASE_URL = "https://sportscore.com/api/"
    }
}
