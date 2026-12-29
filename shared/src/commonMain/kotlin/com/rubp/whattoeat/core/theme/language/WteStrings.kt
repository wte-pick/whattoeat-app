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
    val error: String
    val retry: String
    val back: String
    val more: String
    val dismissSnackbar: String
}

interface HomeStrings {
    val foodChooseTitle: String
    val foodChooseSubtitle: String
    val foodChooseButton: String
    val practicalWebsitesTitle: String
    val practicalWebsitesSubtitle: String
    val speedTestTitle: String
    val speedTestSubtitle: String
    val otherTitle: String
    val otherSubtitle: String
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
