package com.usermanagementdemo.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.usermanagementdemo.data.local.dao.UserDao
import com.usermanagementdemo.data.local.dao.SettingsDao
import com.usermanagementdemo.data.local.entity.UserEntity
import com.usermanagementdemo.data.local.entity.SettingsEntity

@Database(
    entities = [UserEntity::class, SettingsEntity::class],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun personDao(): UserDao
    abstract fun settingsDao(): SettingsDao
}

