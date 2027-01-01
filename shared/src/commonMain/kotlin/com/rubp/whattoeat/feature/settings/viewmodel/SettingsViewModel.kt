package com.rubp.whattoeat.feature.settings.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rubp.whattoeat.app.logging.DeduplicatingExceptionLogRecorder
import com.rubp.whattoeat.core.theme.ThemeMode
import com.rubp.whattoeat.core.ui.feedback.UiFeedback
import com.rubp.whattoeat.core.ui.async.UiFlowHandler
import com.rubp.whattoeat.core.ui.async.UiTaskRunner
import com.rubp.whattoeat.feature.settings.data.repository.SettingsRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class SettingsViewModel(
    private val settingsRepository: SettingsRepository,
    feedback: UiFeedback,
    recorder: DeduplicatingExceptionLogRecorder
): ViewModel() {

    private val tag = "SettingsViewModel"

    private val handler = UiFlowHandler(
        tag = tag,
        feedback = feedback,
        recorder = recorder
    )
    private val runner = UiTaskRunner(
        scope = viewModelScope,
        tag = tag,
        feedback = feedback,
        recorder = recorder
    )

    val themeModeStateFlow: StateFlow<ThemeMode> = handler.asReadValue(
        flow = settingsRepository.themeModeFlow,
        errorMessageProvider = { it.settings.themeUnavailable },
        errorLogMessage = "Failed to observe theme mode"
    ).stateIn(
        scope = viewModelScope,
        started = SharingStarted.Eagerly,
        initialValue = ThemeMode.SYSTEM
    )

    fun saveThemeMode(themeMode: ThemeMode) = runner.launch(
        errorLogMessage = "Failed to save theme mode"
    ) {
        settingsRepository.saveThemeMode(themeMode)
    }
}
