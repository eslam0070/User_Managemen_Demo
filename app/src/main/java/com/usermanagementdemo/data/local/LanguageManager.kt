package com.usermanagementdemo.data.local

import android.app.LocaleManager
import android.content.Context
import android.os.Build
import android.os.LocaleList
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import com.usermanagementdemo.data.local.dao.SettingsDao
import com.usermanagementdemo.data.local.entity.SettingsEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LanguageManager @Inject constructor(
    private val settingsDao: SettingsDao
) {
    fun getCurrentLanguage(): Flow<String> {
        return settingsDao.getSettings().map { it?.languageCode ?: "en" }
    }

    suspend fun getLanguageCodeSync(): String {
        return settingsDao.getLanguageCode() ?: "en"
    }

    suspend fun setLanguage(context: Context, languageCode: String) {
        // Save to database
        settingsDao.saveSettings(SettingsEntity(id = 1, languageCode = languageCode))

        // Apply language change
        applyLanguage(context, languageCode)
    }

    fun applyLanguage(context: Context, languageCode: String) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            context.getSystemService(LocaleManager::class.java)
                .applicationLocales = LocaleList.forLanguageTags(languageCode)
        } else {
            AppCompatDelegate.setApplicationLocales(
                LocaleListCompat.forLanguageTags(languageCode)
            )
        }
    }

    fun isArabic(languageCode: String): Boolean = languageCode == "ar"

    fun toggleLanguage(currentLanguage: String): String {
        return if (currentLanguage == "ar") "en" else "ar"
    }
}

