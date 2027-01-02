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
    val menu: String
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
    val choose: FoodChooseStrings
    val edit: FoodEditStrings

    val deleteFoodSuccess: String
    val ignoreChosenFoodSuccess: String
    val restoreAllSuccess: String
    val clearSelectionSuccess: String
    val exportTableSuccess: String
    val importTableSuccess: String
    val deleteTableSuccess: String
    val foodNotFound: String
    val foodTableNotFound: String
    val invalidFoodTableJson: String
    val noClipboardTableData: String
    val noFoodSelected: String
    val noTableSelected: String

    interface FoodChooseStrings {
        val title: String
        val loading: String
        val error: String
        val noTableSelected: String
        val noAvailableFood: String
        val idle: String
        val query: String
        val clear: String
        val ignore: String
        val restoreAll: String
        val edit: String
    }
    interface FoodEditStrings {
        val title: String
        val createTable: String
        val createTableLabel: String
        val renameTable: String
        val renameTableLabel: String
        val deleteTable: String
        val deleteTableMessage: String
        val importTable: String
        val exportTable: String
        val deleteFood: String
        val deleteFoodMessage: String
        val editFoodNameHint: String
        val editFoodWeightError: String
        val help: String
        val helpSelectionMessage: String
        val helpDeleteFoodMessage: String
        val helpImportAndExportTableMessage: String
        val helpConfirm: String
        val addFood: String
        val save: String
        val marked: String
        val selection: String
        val name: String
        val weight: String
    }
}

interface WebsitesStrings {
    val title: String
    val ehallTitle: String
    val ehallSubtitle: String
    val electricityTitle: String
    val electricitySubtitle: String
    val laborEducationTitle: String
    val laborEducationSubtitle: String
    val cetTitle: String
    val cetSubtitle: String
    val courseSelectionTitle: String
    val courseSelectionSubtitle: String
    val socialPracticeTitle: String
    val socialPracticeSubtitle: String
    val bilibiliTitle: String
    val bilibiliSubtitle: String
    val ipCheckTitle: String
    val ipCheckSubtitle: String
}

interface LogsStrings {
    val title: String
    val loadError: String
    val refresh: String
    val empty: String
    val emptyFile: String
    fun fileMeta(fileName: String, sizeBytes: Long): String
    fun recordTitle(number: Int): String
    val copyLog: String
    val copySuccess: String
}

interface SettingsStrings {
    val themeTitle: String
    val themeSubtitle: String
    val themeSystemTitle: String
    val themeSystemDescription: String
    val themeLightTitle: String
    val themeLightDescription: String
    val themeDarkTitle: String
    val themeDarkDescription: String
    val themeUnavailable: String
    val appInfoTitle: String
    val aboutTitle: String
    fun version(versionName: String): String
    val viewLogsTitle: String
    val viewLogsSubtitle: String
}

interface OtherStrings {
    val title: String
    val nothingHere: String
    val whyStillClicking: String
    val reallyNothing: String
    val reachedTheEnd: String
    val youWin: String
    val mysteryButton: String
}
