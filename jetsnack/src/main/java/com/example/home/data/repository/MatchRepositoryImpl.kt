package com.example.home.data.repository

import com.example.home.data.mapper.toDomain
import com.example.home.data.remote.SportScoreApi
import com.example.home.domain.model.Match
import com.example.home.domain.repository.MatchRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

/**
 * Default [MatchRepository] backed by the SportScore [SportScoreApi].
 * Network work is moved off the main thread via the injected IO dispatcher.
 */
class MatchRepositoryImpl @Inject constructor(
    private val api: SportScoreApi,
    private val ioDispatcher: CoroutineDispatcher,
) : MatchRepository {

    override suspend fun getMatches(sport: String, limit: Int): Flow<List<Match>> =
        flow {
            emit(
                api.getMatches(sport = sport, limit = limit).matches.map { it.toDomain() }
            )
        }
            .flowOn(ioDispatcher)

}
