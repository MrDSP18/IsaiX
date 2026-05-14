package com.isaix.core.database

import com.isaix.db.IsaiXDatabase
import app.cash.sqldelight.db.SqlDriver

class DatabaseFactory(private val driver: SqlDriver) {
    fun createDatabase(): IsaiXDatabase {
        return IsaiXDatabase(driver)
    }
}
