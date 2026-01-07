package com.usermanagementdemo.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.usermanagementdemo.data.local.dao.PersonDao
import com.usermanagementdemo.data.local.dao.SettingsDao
import com.usermanagementdemo.data.local.entity.PersonEntity
import com.usermanagementdemo.data.local.entity.SettingsEntity

@Database(
    entities = [PersonEntity::class, SettingsEntity::class],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun personDao(): PersonDao
    abstract fun settingsDao(): SettingsDao
}

