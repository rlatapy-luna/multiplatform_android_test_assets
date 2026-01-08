package com.rlatapy.local

import androidx.room.AutoMigration
import androidx.room.ConstructedBy
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.RoomDatabaseConstructor
import androidx.sqlite.SQLiteDriver
import com.rlatapy.local.RoomAppDatabase.Companion.DatabaseVersion
import com.rlatapy.local.model.RoomUser

@Database(
    entities = [
        RoomUser::class,
    ],
    autoMigrations = [
        AutoMigration(from = 1, to = 2),
    ],
    version = DatabaseVersion,
)
@ConstructedBy(AppDatabaseConstructor::class)
abstract class RoomAppDatabase : RoomDatabase() {

    companion object {
        const val DatabaseVersion = 2
    }
}

expect class RoomPlatformBuilder {
    fun builder(): RoomDatabase.Builder<RoomAppDatabase>
    fun getDriver(): SQLiteDriver
}

/**
 * Automatically generates actual implementation.
 */
@Suppress("NO_ACTUAL_FOR_EXPECT")
expect object AppDatabaseConstructor : RoomDatabaseConstructor<RoomAppDatabase> {
    override fun initialize(): RoomAppDatabase
}

internal const val DatabaseName: String = "com.rlatapy.db"

@Suppress("SpreadOperator")
fun buildRoomDatabase(
    builder: RoomPlatformBuilder,
): RoomAppDatabase {
    return builder
        .builder()
        .setDriver(builder.getDriver())
        .build()
}
