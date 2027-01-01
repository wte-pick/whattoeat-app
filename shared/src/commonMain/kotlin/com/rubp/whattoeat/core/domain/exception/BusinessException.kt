package com.rubp.whattoeat.core.domain.exception

import com.rubp.whattoeat.core.theme.language.WteStrings

abstract class BusinessException(
    val messageProvider: (WteStrings) -> String
): Exception()
