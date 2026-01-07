package com.usermanagementdemo.presentation.home

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.usermanagementdemo.data.local.LanguageManager
import com.usermanagementdemo.domain.usecase.GetAllPersonsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getAllPersonsUseCase: GetAllPersonsUseCase,
    private val languageManager: LanguageManager
) : ViewModel() {

    private val _state = MutableStateFlow(HomeState())
    val state: StateFlow<HomeState> = _state.asStateFlow()

    val currentLanguage: StateFlow<String> = languageManager.getCurrentLanguage()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), "en")

    init {
        loadPersons()
    }

    private fun loadPersons() {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true)
            getAllPersonsUseCase().collect { persons ->
                _state.value = _state.value.copy(
                    persons = persons,
                    isLoading = false
                )
            }
        }
    }

    fun toggleLanguage(context: Context) {
        viewModelScope.launch {
            val newLanguage = languageManager.toggleLanguage(currentLanguage.value)
            languageManager.setLanguage(context, newLanguage)
        }
    }
}

