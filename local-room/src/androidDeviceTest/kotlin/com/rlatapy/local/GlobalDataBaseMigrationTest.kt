package com.rlatapy.local

import kotlin.test.Test

class GlobalDataBaseMigrationTest : RoomAppDatabaseAndroidTest() {
    @Test
    fun empty_database_migration_from_1_to_last_test() {
        val migrationTestHelper = getMigrationTestHelper()
        migrationTestHelper.createDatabase(1).close()
        migrationTestHelper.runMigrationsAndValidate(RoomAppDatabase.DatabaseVersion).close()
    }
}
