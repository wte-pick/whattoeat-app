package com.rubp.whattoeat.core.ui.async

import co.touchlab.kermit.Logger
import com.rubp.whattoeat.app.logging.DeduplicatingExceptionLogRecorder
import com.rubp.whattoeat.core.theme.language.WteStrings
import com.rubp.whattoeat.core.ui.feedback.UiFeedback
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import kotlin.coroutines.cancellation.CancellationException

/**
 * 统一处理只读 [Flow] 的上游异常：
 * - [Exception]：记录日志，按方法转为 [ReadState.Error] 或通过 [feedback] 提示，随后结束流（不自动重订阅）
 * - [CancellationException] 直接重抛；其他 [Throwable] 去重记录后重抛
 *
 * @param tag 日志标签
 * @param feedback 消息与错误反馈器（由 AppContainer 注入）
 * @param recorder 异常日志去重记录器（由 AppContainer 注入）
 */
class UiFlowHandler(
    tag: String,
    private val feedback: UiFeedback,
    private val recorder: DeduplicatingExceptionLogRecorder
) {
    private val log = Logger.withTag(tag)

    /**
     * 将 [flow] 转为 [ReadState]：开始发射 [ReadState.Loading]，正常值映射为 [ReadState.Success]，
     * 发生 [Exception] 时发射 [ReadState.Error]（不触发 [feedback]）。
     *
     * @param flow 待观察的原始数据流
     * @param errorLogMessage 读取发生异常/错误时的日志描述（英文）
     */
    fun <T> asReadState(
        flow: Flow<T>,
        errorLogMessage: String
    ): Flow<ReadState<T>> =
        flow.map<T, ReadState<T>> { data ->
            ReadState.Success(data)
        }.onStart {
            emit(ReadState.Loading)
        }.catch { cause ->
            when(cause) {
                is CancellationException -> throw cause // 协程取消的信号
                is Exception -> {
                    log.e(cause) { errorLogMessage }
                    emit(ReadState.Error(cause))
                }
                else -> {
                    try {
                        recorder.recordOnce(cause) {
                            log.e(cause) { errorLogMessage }
                        }
                    } finally {
                        throw cause
                    }
                }
            }
        }

    /**
     * 保留 [flow] 原始值类型，发生 [Exception] 时通过 [feedback] 发送 [errorMessageProvider] 提供的提示。
     *
     * @param flow 待观察的原始数据流
     * @param errorMessageProvider 读取失败时的提示文案
     * @param errorLogMessage 读取发生异常/错误时的日志描述（英文）
     */
    fun <T> asReadValue(
        flow: Flow<T>,
        errorMessageProvider: (WteStrings) -> String,
        errorLogMessage: String
    ): Flow<T> = flow.catch { cause ->
        when (cause) {
            is CancellationException -> throw cause // 协程取消的信号
            is Exception -> {
                log.e(cause) { errorLogMessage }
                feedback.showMessage(errorMessageProvider)
            }
            else -> {
                try {
                    recorder.recordOnce(cause) {
                        log.e(cause) { errorLogMessage }
                    }
                } finally {
                    throw cause
                }
            }
        }
    }
}
