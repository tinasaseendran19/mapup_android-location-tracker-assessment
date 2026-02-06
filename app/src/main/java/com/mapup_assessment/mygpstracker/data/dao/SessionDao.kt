package com.mapup_assessment.mygpstracker.data.dao

import androidx.room.*
import com.mapup_assessment.mygpstracker.data.entity.SessionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SessionDao {

    @Insert
    suspend fun insert(session: SessionEntity): Long

    @Query("UPDATE sessions SET endTime = :endTime WHERE id = :id")
    suspend fun endSession(id: Long, endTime: Long)

    @Query(
        """
    SELECT * FROM sessions 
    WHERE endTime IS NULL 
    ORDER BY startTime DESC 
    LIMIT 1  
"""
    )
    fun getLatestActiveSession(): Flow<SessionEntity>

    @Query("SELECT * FROM sessions WHERE endTime IS NULL ORDER BY startTime DESC LIMIT 1")
    suspend fun getActiveSession(): SessionEntity?


    @Query(
        """
        SELECT * FROM sessions
        ORDER BY startTime DESC
    """
    )
    fun getAllSessions(): Flow<List<SessionEntity>>

    @Query("SELECT * FROM sessions ORDER BY startTime DESC")
    suspend fun getAllSessionsOnce(): List<SessionEntity>
}