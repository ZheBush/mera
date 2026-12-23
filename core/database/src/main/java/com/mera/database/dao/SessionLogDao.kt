package com.mera.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.mera.database.entity.SessionLogEntity
import com.mera.model.analytics.AppUsageTuple
import com.mera.model.analytics.DayUsageTuple
import kotlinx.coroutines.flow.Flow

@Dao
interface SessionLogDao {

    @Query("SELECT * FROM session_logs ORDER BY id DESC LIMIT 10")
    suspend fun debugLastLogs(): List<SessionLogEntity>

    @Insert
    suspend fun insert(entity: SessionLogEntity)

    @Query(
        """
        SELECT packageName,
               MAX(appName) AS appName,
               SUM(durationMs) AS totalDurationMs,
               COUNT(*) AS sessionsCount
        FROM session_logs
        WHERE dayEpochDay BETWEEN :fromEpochDay AND :toEpochDay
          AND wasCanceledOnInterceptor = 0
        GROUP BY packageName
        ORDER BY totalDurationMs DESC
        """
    )
    fun observeUsageByApp(fromEpochDay: Long, toEpochDay: Long): Flow<List<AppUsageTuple>>

    @Query(
        """
        SELECT dayEpochDay,
               SUM(durationMs) AS totalDurationMs
        FROM session_logs
        WHERE dayEpochDay BETWEEN :fromEpochDay AND :toEpochDay
          AND wasCanceledOnInterceptor = 0
        GROUP BY dayEpochDay
        ORDER BY dayEpochDay ASC
        """
    )
    fun observeDailyTotals(fromEpochDay: Long, toEpochDay: Long): Flow<List<DayUsageTuple>>

    @Query(
        """
        SELECT COUNT(*)
        FROM session_logs
        WHERE dayEpochDay BETWEEN :fromEpochDay AND :toEpochDay
          AND wasCanceledOnInterceptor = 1
        """
    )
    fun observeCanceledCount(fromEpochDay: Long, toEpochDay: Long): Flow<Int>
}