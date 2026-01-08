package com.rlatapy.local

import androidx.room.Room
import androidx.sqlite.driver.NativeSQLiteDriver
import kotlin.test.AfterTest

actual abstract class RobolectricTest actual constructor() {
    protected actual val db: RoomAppDatabase = Room.inMemoryDatabaseBuilder<RoomAppDatabase>()
        .setDriver(NativeSQLiteDriver())
        .build()

    @AfterTest
    fun closeDb() {
        db.close()
    }
}
