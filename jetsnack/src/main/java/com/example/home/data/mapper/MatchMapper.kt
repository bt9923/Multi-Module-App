package com.example.home.data.mapper

import com.example.home.data.remote.dto.MatchDto
import com.example.home.domain.model.Match
import com.example.home.domain.model.Team

/** Maps the network DTOs into the domain models consumed by the UI. */
fun MatchDto.toDomain(): Match = Match(
    id = url ?: "${home.orEmpty()}-${away.orEmpty()}-${time.orEmpty()}",
    status = statusText ?: status.orEmpty(),
    competition = competition.orEmpty(),
    competitionLogoUrl = competitionLogo.toLogoOrNull(),
    time = time.orEmpty(),
    homeTeam = Team(name = home.orEmpty(), logoUrl = homeLogo.toLogoOrNull()),
    awayTeam = Team(name = away.orEmpty(), logoUrl = awayLogo.toLogoOrNull()),
    homeScore = homeScore,
    awayScore = awayScore,
)

/** The API returns "" for missing logos; normalise those to null. */
private fun String?.toLogoOrNull(): String? = this?.takeIf { it.isNotBlank() }
