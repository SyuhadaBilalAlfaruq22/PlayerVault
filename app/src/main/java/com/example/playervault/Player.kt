package com.example.playervault

import com.google.gson.annotations.SerializedName

data class PlayerResponse(
    @SerializedName("player")
    val players: List<Player>?
)

data class Player(
    val idPlayer: String,
    val strPlayer: String,
    val strTeam: String,
    val strPosition: String,
    val strThumb: String?,
    val strDescriptionEN: String?,
    val dateBorn: String?,
    val strHeight: String?,
    val strWeight: String?,
    val strNationality: String?
)
