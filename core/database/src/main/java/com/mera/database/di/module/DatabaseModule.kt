package com.mera.database.di.module

import android.content.Context
import androidx.room.Room
import com.mera.database.MechanicsSeedCallback
import com.mera.database.dao.AppConfigDao
import com.mera.database.dao.AppStateDao
import com.mera.database.dao.MechanicsConfigDao
import com.mera.database.dao.SessionLogDao
import com.mera.database.di.AppDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideAppDatabase(
        @ApplicationContext context: Context,
        seedCallback: MechanicsSeedCallback
    ): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "digital_wellbeing.db"
        )
            .addCallback(seedCallback)
            .build()
    }

    @Provides
    @Singleton
    fun provideAppStateDao(db: AppDatabase): AppStateDao {
        return db.appStateDao()
    }

    @Provides
    @Singleton
    fun provideAppConfigDao(db: AppDatabase): AppConfigDao {
        return db.appConfigDao()
    }

    @Provides
    @Singleton
    fun provideMechanicsConfigDao(db: AppDatabase): MechanicsConfigDao {
        return db.mechanicsConfigDao()
    }

    @Provides
    @Singleton
    fun provideSessionLogDao(db: AppDatabase): SessionLogDao {
        return db.sessionLogDao()
    }
}