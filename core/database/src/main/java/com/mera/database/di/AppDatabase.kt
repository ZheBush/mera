package com.mera.database.di

import androidx.room.Database
import androidx.room.RoomDatabase
import com.mera.database.dao.AppStateDao
import com.mera.database.entity.AppStateEntity

@Database(
    entities = [AppStateEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun appStateDao(): AppStateDao
}