package com.rlatapy.local

import androidx.room.testing.MigrationTestHelper
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.After
import org.junit.Before

abstract class RoomAppDatabaseAndroidTest {
    private val instrumentation = InstrumentationRegistry.getInstrumentation()

    private val testDbName = "com.rlatapy-test.db"

    @Before
    fun setUp() {
        instrumentation.targetContext.deleteDatabase(testDbName)
    }

    @After
    fun tearsDown() {
        instrumentation.targetContext.deleteDatabase(testDbName)
    }

    protected fun getMigrationTestHelper(): MigrationTestHelper {
        return MigrationTestHelper(
            instrumentation = instrumentation,
            file = instrumentation.targetContext.getDatabasePath(testDbName),
            driver = BundledSQLiteDriver(),
            databaseClass = RoomAppDatabase::class,
        )
    }
}
