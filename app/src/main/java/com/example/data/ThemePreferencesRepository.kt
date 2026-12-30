package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.ui.theme.ThemeMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException

private val Context.univoThemeDataStore: DataStore<Preferences> by
  preferencesDataStore(name = "univo_preferences")

class ThemePreferencesRepository(private val context: Context) {

  private object Keys {
    val THEME_MODE = stringPreferencesKey("theme_mode")
  }

  val themeMode: Flow<ThemeMode> =
    context.univoThemeDataStore.data
      .catch { exception ->
        if (exception is IOException) {
          emit(androidx.datastore.preferences.core.emptyPreferences())
        } else {
          throw exception
        }
      }
      .map { preferences ->
        val raw = preferences[Keys.THEME_MODE] ?: ThemeMode.DARK.name
        runCatching { ThemeMode.valueOf(raw) }.getOrDefault(ThemeMode.DARK)
      }

  suspend fun setThemeMode(mode: ThemeMode) {
    context.univoThemeDataStore.edit { preferences ->
      preferences[Keys.THEME_MODE] = mode.name
    }
  }
}
