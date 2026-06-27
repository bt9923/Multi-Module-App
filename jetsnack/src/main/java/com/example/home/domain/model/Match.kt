package com.example.home.domain.model

/**
 * Domain representation of a single match, decoupled from the network DTOs.
 * The UI ([com.example.home.ui.view.ResultCard]) consumes this model.
 */
data class Match(
    /** Stable identifier; the API has no id, so the match url is used. */
    val id: String,
    val status: String,
    val competition: String,
    val competitionLogoUrl: String?,
    val time: String,
    val homeTeam: Team,
    val awayTeam: Team,
    val homeScore: Int?,
    val awayScore: Int?,
)

data class Team(
    val name: String,
    val logoUrl: String?,
)
