package com.rubp.whattoeat.core.ui.feedback

import com.rubp.whattoeat.core.theme.language.WteStrings
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow

class UiFeedback {
    private val _messageSharedFlow = MutableSharedFlow<(WteStrings) -> String>()
    val messageSharedFlow: SharedFlow<(WteStrings) -> String> = _messageSharedFlow.asSharedFlow()

    private val _errorSharedFlow = MutableSharedFlow<Exception>()
    val errorSharedFlow: SharedFlow<Exception> = _errorSharedFlow.asSharedFlow()


    suspend fun showMessage(messageProvider: (WteStrings) -> String) {
        _messageSharedFlow.emit(messageProvider)
    }

    suspend fun showError(exception: Exception) {
        _errorSharedFlow.emit(exception)
    }

}
