package com.udacity.project.spire.data.local.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.udacity.project.spire.data.local.converter.VisitStatusConverter
import com.udacity.project.spire.data.local.dao.BuildingDao
import com.udacity.project.spire.data.local.dao.BuildingRemoteKeysDao
import com.udacity.project.spire.data.local.dao.CityDao
import com.udacity.project.spire.data.local.dao.CountryDao
import com.udacity.project.spire.data.local.entity.BuildingEntity
import com.udacity.project.spire.data.local.entity.BuildingRemoteKeys
import com.udacity.project.spire.data.local.entity.CityEntity
import com.udacity.project.spire.data.local.entity.CountryEntity

@Database(
    entities = [
        BuildingEntity::class,
        CityEntity::class,
        CountryEntity::class,
        BuildingRemoteKeys::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(VisitStatusConverter::class)
abstract class SpireDatabase : RoomDatabase() {

    /**
     * Provides access to BuildingDao for database operations.
     */
    abstract fun buildingDao(): BuildingDao

    /**
     * Provides access to CityDao for database operations.
     */
    abstract fun cityDao(): CityDao

    /**
     * Provides access to CountryDao for database operations.
     */
    abstract fun countryDao(): CountryDao

    /**
     * Provides access to BuildingRemoteKeysDao for pagination operations.
     */
    abstract fun buildingRemoteKeysDao(): BuildingRemoteKeysDao

    companion object Companion {
        private const val DATABASE_NAME = "spire_database"

        @Volatile
        private var INSTANCE: SpireDatabase? = null

        /**
         * Get the singleton instance of BuildingDatabase.
         * Uses double-check locking pattern to ensure thread safety.
         *
         * @param context Application context
         * @return The BuildingDatabase instance
         */
        fun getInstance(context: Context): SpireDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: buildDatabase(context).also { INSTANCE = it }
            }
        }

        private fun buildDatabase(context: Context): SpireDatabase {
            return Room.databaseBuilder(
                context.applicationContext,
                SpireDatabase::class.java,
                DATABASE_NAME
            )
                .fallbackToDestructiveMigration()
                .build()
        }
    }
}