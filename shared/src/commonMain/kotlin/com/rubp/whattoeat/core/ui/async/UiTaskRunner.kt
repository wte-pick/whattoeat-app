package com.rubp.whattoeat.core.ui.async

import co.touchlab.kermit.Logger
import com.rubp.whattoeat.app.logging.DeduplicatingExceptionLogRecorder
import com.rubp.whattoeat.core.domain.exception.BusinessException
import com.rubp.whattoeat.core.theme.language.WteStrings
import com.rubp.whattoeat.core.ui.feedback.UiFeedback
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

/**
 * 统一执行 UI 任务，并按规则处理结果与异常：
 * - 成功：若提供成功提示，通过 [feedback] 发送消息
 * - [BusinessException]：通过 [feedback] 提示用户，不记录日志
 * - 其他 [Exception]：记录日志，并通过 [feedback] 显示错误
 * - [CancellationException] 直接重抛；其他 [Throwable] 去重记录后重抛
 *
 * @param scope 协程作用域（用于执行异步任务及异步发送反馈）
 * @param tag 日志标签
 * @param feedback 消息与错误反馈器（由 AppContainer 注入）
 * @param recorder 异常日志去重记录器（由 AppContainer 注入）
 */
class UiTaskRunner(
    private val scope: CoroutineScope,
    tag: String,
    private val feedback: UiFeedback,
    private val recorder: DeduplicatingExceptionLogRecorder
) {
    private val log = Logger.withTag(tag)

    /**
     * 在 [scope] 中异步执行 [task]。
     *
     * @param successMessageProvider 成功提示文案，null 表示不提示
     * @param errorLogMessage 非业务异常/错误时的日志描述（英文）
     * @param task 待执行的挂起任务
     */
    fun launch(
        successMessageProvider: ((WteStrings) -> String)? = null,
        errorLogMessage: String,
        task: suspend () -> Unit
    ): Job = scope.launch {
        try {
            task()
        } catch (exception: CancellationException) {
            throw exception
        } catch (exception: BusinessException) {
            feedback.showMessage(exception.messageProvider)
            return@launch
        } catch (exception: Exception) {
            log.e(exception) { errorLogMessage }
            feedback.showError(exception)
            return@launch
        } catch (cause: Throwable) {
            try {
                recorder.recordOnce(cause) {
                    log.e(cause) { errorLogMessage }
                }
            } finally {
                throw cause
            }
        }

        successMessageProvider?.let{ feedback.showMessage(it) }
    }

    /**
     * 在调用线程同步执行 [task]，结果反馈通过 [scope] 异步发送。
     *
     * @param successMessageProvider 成功提示文案，null 表示不提示
     * @param errorLogMessage 非业务异常/错误时的日志描述（英文）
     * @param task 待执行的同步任务
     */
    fun execute(
        successMessageProvider: ((WteStrings) -> String)? = null,
        errorLogMessage: String,
        task: () -> Unit
    ) {
        try {
            task()
        } catch (exception: CancellationException) {
            throw exception
        } catch (exception: BusinessException) {
            scope.launch { feedback.showMessage(exception.messageProvider) }
            return
        } catch (exception: Exception) {
            log.e(exception) { errorLogMessage }
            scope.launch { feedback.showError(exception) }
            return
        } catch (cause: Throwable) {
            try {
                recorder.recordOnce(cause) {
                    log.e(cause) { errorLogMessage }
                }
            } finally {
                throw cause
            }
        }

        successMessageProvider?.let { messageProvider ->
            scope.launch {
                feedback.showMessage(messageProvider)
            }
        }
    }
}
