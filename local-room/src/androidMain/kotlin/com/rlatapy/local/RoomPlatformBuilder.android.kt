package com.rlatapy.local

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.SQLiteDriver
import androidx.sqlite.driver.AndroidSQLiteDriver
import androidx.sqlite.driver.bundled.BundledSQLiteDriver

actual class RoomPlatformBuilder(private val context: Context, private val isDebug: Boolean) {
    actual fun getDriver(): SQLiteDriver = if (isDebug) AndroidSQLiteDriver() else BundledSQLiteDriver()
    actual fun builder(): RoomDatabase.Builder<RoomAppDatabase> {
        return Room.databaseBuilder<RoomAppDatabase>(context = context, name = context.getDatabasePath(DatabaseName).absolutePath)
    }
}
