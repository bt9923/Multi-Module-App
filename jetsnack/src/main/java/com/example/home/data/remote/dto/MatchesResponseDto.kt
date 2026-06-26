package com.example.home.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Mirrors the JSON returned by `GET widget/matches/?sport=football&limit=20`.
 */
@Serializable
data class MatchesResponseDto(
    @SerialName("sport") val sport: String? = null,
    @SerialName("count") val count: Int = 0,
    @SerialName("matches") val matches: List<MatchDto> = emptyList(),
    @SerialName("updated") val updated: String? = null,
)

@Serializable
data class MatchDto(
    @SerialName("home") val home: String? = null,
    @SerialName("away") val away: String? = null,
    @SerialName("home_logo") val homeLogo: String? = null,
    @SerialName("away_logo") val awayLogo: String? = null,
    @SerialName("home_score") val homeScore: Int? = null,
    @SerialName("away_score") val awayScore: Int? = null,
    @SerialName("status") val status: String? = null,
    @SerialName("status_text") val statusText: String? = null,
    @SerialName("time") val time: String? = null,
    @SerialName("competition") val competition: String? = null,
    @SerialName("competition_logo") val competitionLogo: String? = null,
    @SerialName("url") val url: String? = null,
)
