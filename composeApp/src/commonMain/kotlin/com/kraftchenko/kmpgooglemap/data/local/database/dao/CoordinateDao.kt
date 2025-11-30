package com.kraftchenko.kmpgooglemap.data.local.database.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.kraftchenko.kmpgooglemap.data.local.database.entities.CoordinateEntity
import com.rickclephas.kmp.nativecoroutines.NativeCoroutines
import kotlinx.coroutines.flow.Flow

@Dao
interface CoordinateDao {
    @Throws(Exception::class)
    @Query("SELECT * FROM coordinates")
    suspend fun getAllCoordinates(): List<CoordinateEntity>

    @NativeCoroutines
    @Query("SELECT * FROM coordinates")
    fun getCoordinatesFlow(): Flow<List<CoordinateEntity>>

    @Throws(Exception::class)
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addCoordinates(coordinateEntity: CoordinateEntity)

    @Throws(Exception::class)
    @Delete
    suspend fun deleteCoordinate(coordinateEntity: CoordinateEntity)
}