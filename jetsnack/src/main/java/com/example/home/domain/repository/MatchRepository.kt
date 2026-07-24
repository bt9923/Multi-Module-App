package com.example.home.domain.repository

import com.example.home.domain.model.Match
import kotlinx.coroutines.flow.Flow

/**
 * Abstraction over the matches data source. The implementation lives in the data
 * layer ([com.example.home.data.repository.MatchRepositoryImpl]) and is bound via Hilt.
 */
interface MatchRepository {

    /**
     * Fetches matches for the given [sport].
     *
     * @return [Result] wrapping the list of matches, or the failure that occurred.
     */
    suspend fun getMatches(sport: String = "football", limit: Int = 20): Flow<List<Match>>
}
