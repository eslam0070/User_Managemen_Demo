package com.usermanagementdemo.di

import android.content.Context
import androidx.room.Room
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.usermanagementdemo.data.local.LanguageManager
import com.usermanagementdemo.data.local.dao.PersonDao
import com.usermanagementdemo.data.local.dao.SettingsDao
import com.usermanagementdemo.data.local.database.AppDatabase
import com.usermanagementdemo.data.repository.PersonRepositoryImpl
import com.usermanagementdemo.domain.repository.PersonRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    private val MIGRATION_1_2 = object : Migration(1, 2) {
        override fun migrate(database: SupportSQLiteDatabase) {
            database.execSQL(
                "CREATE TABLE IF NOT EXISTS settings (id INTEGER PRIMARY KEY NOT NULL, languageCode TEXT NOT NULL DEFAULT 'en')"
            )
        }
    }

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "todolist_database"
        )
        .addMigrations(MIGRATION_1_2)
        .build()
    }

    @Provides
    @Singleton
    fun providePersonDao(database: AppDatabase): PersonDao {
        return database.personDao()
    }

    @Provides
    @Singleton
    fun provideSettingsDao(database: AppDatabase): SettingsDao {
        return database.settingsDao()
    }

    @Provides
    @Singleton
    fun provideLanguageManager(settingsDao: SettingsDao): LanguageManager {
        return LanguageManager(settingsDao)
    }

    @Provides
    @Singleton
    fun providePersonRepository(personDao: PersonDao): PersonRepository {
        return PersonRepositoryImpl(personDao)
    }
}


