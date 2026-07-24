package com.example.home.domain.usecase

import com.example.home.domain.model.Match
import com.example.home.domain.repository.MatchRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetMatchUseCase @Inject constructor(
    private val matchRepository: MatchRepository
) {

    suspend operator fun invoke(): Flow<List<Match>> {
        return matchRepository.getMatches("football", 10)
    }
}