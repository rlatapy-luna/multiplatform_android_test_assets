package com.rlatapy.local.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(
    tableName = "User",
)
data class RoomUser(
    @PrimaryKey
    val id: Int,
    val firstName: String?,
    val lastName: String?,
)

