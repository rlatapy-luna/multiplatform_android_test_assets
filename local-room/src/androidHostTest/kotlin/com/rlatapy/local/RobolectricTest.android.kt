package com.rlatapy.local

import androidx.room.Room
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import kotlin.test.AfterTest

@RunWith(RobolectricTestRunner::class)
@Config(manifest = Config.NONE)
actual abstract class RobolectricTest actual constructor() {

    protected actual val db: RoomAppDatabase = Room
        .inMemoryDatabaseBuilder(InstrumentationRegistry.getInstrumentation().context, RoomAppDatabase::class.java)
        .build()

    @AfterTest
    fun closeDb() {
        db.close()
    }
}
