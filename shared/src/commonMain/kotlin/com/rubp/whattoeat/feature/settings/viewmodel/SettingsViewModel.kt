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
import com.rubp.whattoeat.core.i18n.AppLanguage
import com.rubp.whattoeat.core.i18n.applyAppLanguage
import org.jetbrains.compose.resources.stringResource
import whattoeat.shared.generated.resources.Res
import whattoeat.shared.generated.resources.settings_theme_unavailable
import whattoeat.shared.generated.resources.settings_language_unavailable
class SettingsViewModel(
    private val settingsRepository: SettingsRepository,
    feedback: UiFeedback,
    recorder: DeduplicatingExceptionLogRecorder
): ViewModel() {

    private val tag = "SettingsViewModel"

    private val handler = UiFlowHandler(
        tag = tag,
        recorder = recorder,
        onMessage = feedback::showMessage
    )
    private val runner = UiTaskRunner(
        scope = viewModelScope,
        tag = tag,
        recorder = recorder,
        onMessage = feedback::showMessage,
        onError = feedback::showError
    )

    val themeModeStateFlow: StateFlow<ThemeMode> = handler.asReadValue(
        flow = settingsRepository.themeModeFlow,
        errorMessage = Res.string.settings_theme_unavailable,
        errorLogMessage = "Failed to observe theme mode"
    ).stateIn(
        scope = viewModelScope,
        started = SharingStarted.Eagerly,
        initialValue = ThemeMode.System
    )

    fun saveThemeMode(themeMode: ThemeMode) = runner.launch(
        errorLogMessage = "Failed to save theme mode"
    ) {
        settingsRepository.saveThemeMode(themeMode)
    }



    val appLanguageStateFlow: StateFlow<AppLanguage> =
        handler.asReadValue(
            flow = settingsRepository.appLanguageFlow,
            errorMessage = Res.string.settings_language_unavailable,
            errorLogMessage = "Failed to observe app language"
        ).stateIn(
            scope = viewModelScope,
            started = SharingStarted.Eagerly,
            initialValue = settingsRepository.currentAppLanguage()
        )

    fun saveAppLanguage(language: AppLanguage) = runner.launch(
        errorLogMessage = "Failed to save app language"
    ) {
        settingsRepository.saveAppLanguage(language)
        applyAppLanguage(language)
    }
}
