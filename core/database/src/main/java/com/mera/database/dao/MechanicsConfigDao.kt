package com.mera.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.mera.database.entity.MechanicsConfigEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MechanicsConfigDao {

    @Query("SELECT * FROM mechanics_config WHERE id = 1")
    suspend fun observeConfig(): MechanicsConfigEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(entity: MechanicsConfigEntity)
}