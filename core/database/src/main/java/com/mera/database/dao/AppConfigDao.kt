package com.mera.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.mera.database.entity.AppConfigEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface AppConfigDao {

    @Query("SELECT * FROM app_configs WHERE packageName = :packageName LIMIT 1")
    suspend fun getAppConfig(packageName: String): AppConfigEntity?

    @Query("SELECT * FROM app_configs ORDER BY appName COLLATE NOCASE ASC")
    fun observeAllApps(): Flow<List<AppConfigEntity>>

    @Query("SELECT * FROM app_configs WHERE isSelected = 1")
    fun observeSelectedApps(): Flow<List<AppConfigEntity>>

    @Query("UPDATE app_configs SET isSelected = :isSelected WHERE packageName = :packageName")
    suspend fun setSelected(packageName: String, isSelected: Boolean)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertIfAbsent(entities: List<AppConfigEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAppConfig(entity: AppConfigEntity)
}