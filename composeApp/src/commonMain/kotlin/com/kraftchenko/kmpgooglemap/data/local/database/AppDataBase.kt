package com.kraftchenko.kmpgooglemap.data.local.database

import androidx.room.ConstructedBy
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.RoomDatabaseConstructor
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import com.kraftchenko.kmpgooglemap.data.local.database.dao.CoordinateDao
import com.kraftchenko.kmpgooglemap.data.local.database.entities.CoordinateEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO


@Database(
    entities = [
        CoordinateEntity::class,
    ],
    version = 1
)
@ConstructedBy(AppDatabaseConstructor::class)
abstract class AppDataBase : RoomDatabase() {
    abstract fun provideCoordinateDao(): CoordinateDao
}

@Suppress("NO_ACTUAL_FOR_EXPECT")
expect object AppDatabaseConstructor : RoomDatabaseConstructor<AppDataBase> {
    override fun initialize(): AppDataBase
}

fun getRoomDatabase(
    builder: RoomDatabase.Builder<AppDataBase>
): AppDataBase {
    return builder
        .setDriver(BundledSQLiteDriver())
        .setQueryCoroutineContext(Dispatchers.IO)
        .build()
}