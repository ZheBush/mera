package com.mera.database.di

import androidx.room.Database
import androidx.room.RoomDatabase
import com.mera.database.dao.AppConfigDao
import com.mera.database.dao.AppStateDao
import com.mera.database.dao.MechanicsConfigDao
import com.mera.database.dao.SessionLogDao
import com.mera.database.entity.AppConfigEntity
import com.mera.database.entity.AppStateEntity
import com.mera.database.entity.MechanicsConfigEntity
import com.mera.database.entity.SessionLogEntity

@Database(
    entities = [
        AppStateEntity::class,
        AppConfigEntity::class,
        MechanicsConfigEntity::class,
        SessionLogEntity::class
    ],
    version = 3,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun appStateDao(): AppStateDao
    abstract fun appConfigDao(): AppConfigDao
    abstract fun mechanicsConfigDao(): MechanicsConfigDao
    abstract fun sessionLogDao(): SessionLogDao
}