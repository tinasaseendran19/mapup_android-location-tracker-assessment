package com.mapup_assessment.mygpstracker.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.mapup_assessment.mygpstracker.data.dao.LocationDao
import com.mapup_assessment.mygpstracker.data.dao.SessionDao
import com.mapup_assessment.mygpstracker.data.entity.LocationEntity
import com.mapup_assessment.mygpstracker.data.entity.SessionEntity

@Database(
    entities = [SessionEntity::class, LocationEntity::class],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun sessionDao(): SessionDao
    abstract fun locationDao(): LocationDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "tracker_db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}