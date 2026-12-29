package com.rubp.whattoeat.core.theme.language

sealed interface WteStrings {
    val app: AppStrings
    val core: CoreStrings
    val home: HomeStrings
    val food: FoodStrings
    val websites: WebsitesStrings
    val logs: LogsStrings
    val settings: SettingsStrings
    val other: OtherStrings
}


interface AppStrings {
    val homeTab: String
    val settingsTab: String
    val fileLoggingUnavailable: String
    val unexpectedErrorTitle: String
    val unexpectedErrorMessage: String
    val gotIt: String
}

interface CoreStrings {
    val confirm: String
    val dismiss: String
    val save: String
    val retry: String
    val back: String
    val more: String
    val dismissSnackbar: String
}

interface HomeStrings {

}

interface FoodStrings {

}

interface WebsitesStrings {

}

interface LogsStrings {

}

interface SettingsStrings {

}

interface OtherStrings {

}
