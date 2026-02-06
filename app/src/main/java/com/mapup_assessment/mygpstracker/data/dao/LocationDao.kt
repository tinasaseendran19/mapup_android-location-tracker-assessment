package com.mapup_assessment.mygpstracker.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.mapup_assessment.mygpstracker.data.entity.LocationEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface LocationDao {
    @Insert
    suspend fun insert(location: LocationEntity)

    @Query(
        """
    SELECT * FROM locations 
    WHERE sessionId = :sessionId 
    ORDER BY timestamp ASC
"""
    )
    fun getLocationsForSession(sessionId: Long): Flow<List<LocationEntity>>

    @Query("SELECT * FROM locations WHERE sessionId = :sessionId ORDER BY timestamp ASC")
    suspend fun getLocationsOnce(sessionId: Long): List<LocationEntity>


}