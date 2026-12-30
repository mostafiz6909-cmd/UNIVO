package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.ServiceCategory
import com.example.data.ThemePreferencesRepository
import com.example.data.UnivoEcosystemCatalog
import com.example.data.UnivoService
import com.example.ui.theme.ThemeMode
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class UniverseFilterState(
  val query: String = "",
  val selectedCategory: ServiceCategory = ServiceCategory.ALL,
)

class UnivoMainViewModel(
  application: Application,
) : AndroidViewModel(application) {

  private val themeRepo = ThemePreferencesRepository(application.applicationContext)

  val themeMode: StateFlow<ThemeMode> =
    themeRepo.themeMode.stateIn(
      scope = viewModelScope,
      started = SharingStarted.WhileSubscribed(5_000),
      initialValue = ThemeMode.DARK,
    )

  private val _universeFilter = MutableStateFlow(UniverseFilterState())
  val universeFilter: StateFlow<UniverseFilterState> = _universeFilter.asStateFlow()

  val filteredUniverseServices: StateFlow<List<UnivoService>> =
    _universeFilter
      .combine(MutableStateFlow(UnivoEcosystemCatalog.services)) { filter, services ->
        filterServices(services, filter.query, filter.selectedCategory)
      }
      .stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = UnivoEcosystemCatalog.services,
      )

  private val _globalSearchQuery = MutableStateFlow("")
  val globalSearchQuery: StateFlow<String> = _globalSearchQuery.asStateFlow()

  val globalSearchResults: StateFlow<List<UnivoService>> =
    _globalSearchQuery
      .combine(MutableStateFlow(UnivoEcosystemCatalog.services)) { query, services ->
        filterServices(services, query, ServiceCategory.ALL)
      }
      .stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = UnivoEcosystemCatalog.services,
      )

  fun setThemeMode(mode: ThemeMode) {
    viewModelScope.launch { themeRepo.setThemeMode(mode) }
  }

  fun updateUniverseQuery(query: String) {
    _universeFilter.update { it.copy(query = query) }
  }

  fun selectUniverseCategory(category: ServiceCategory) {
    _universeFilter.update { it.copy(selectedCategory = category) }
  }

  fun updateGlobalSearchQuery(query: String) {
    _globalSearchQuery.value = query
  }

  private fun filterServices(
    services: List<UnivoService>,
    query: String,
    category: ServiceCategory,
  ): List<UnivoService> {
    val q = query.trim().lowercase()
    return services.filter { service ->
      val matchesCategory = category == ServiceCategory.ALL || service.category == category
      val matchesQuery =
        q.isEmpty() ||
          service.name.lowercase().contains(q) ||
          service.shortTagline.lowercase().contains(q) ||
          service.description.lowercase().contains(q) ||
          service.plannedCapabilities.any { it.lowercase().contains(q) }
      matchesCategory && matchesQuery
    }
  }
}
