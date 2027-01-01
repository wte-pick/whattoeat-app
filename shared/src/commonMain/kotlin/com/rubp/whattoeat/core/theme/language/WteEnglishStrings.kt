package com.rubp.whattoeat.core.theme.language

object WteEnglishStrings : WteStrings {
    override val app = object : AppStrings {
        override val homeTab = "Home"
        override val settingsTab = "Settings"
        override val fileLoggingUnavailable = "File logging is unavailable. Error logs cannot be saved during this session, but other features remain available."
        override val unexpectedErrorTitle = "Unexpected Error"
        override val unexpectedErrorMessage = "Oh no, an unexpected error or unhandled exception occurred."
        override val gotIt = "Got it"
    }
    override val core = object : CoreStrings {
        override val confirm = "Confirm"
        override val dismiss = "Cancel"
        override val save = "Save"
        override val error = "TAT, something went wrong..."
        override val retry = "Retry"
        override val back = "Back"
        override val more = "More"
        override val dismissSnackbar = "Dismiss"
    }
    override val home = object : HomeStrings {
        override val foodChooseTitle = "What to Eat Today"
        override val foodChooseSubtitle = "Pick a random item from your current list"
        override val foodChooseButton = "Start Picking"
        override val practicalWebsitesTitle = "Useful Websites"
        override val practicalWebsitesSubtitle = "Quick access to common services and tools"
        override val speedTestTitle = "Speed Test"
        override val speedTestSubtitle = "Check your current campus network speed"
        override val otherTitle = "Other"
        override val otherSubtitle = "Explore other features"
    }
    override val food = object : FoodStrings {
        override val deleteFoodSuccess = "Deleted"
        override val ignoreChosenFoodSuccess = "Ignored current pick"
        override val recoverAllSuccess = "Restored all ignored foods"
        override val clearSelectionSuccess = "Cleared current selection"
        override val exportTableSuccess = "Exported JSON to clipboard"
        override val importTableSuccess = "Table imported"
        override val deleteTableSuccess = "Table deleted"
        override val foodNotFound = "This food no longer exists"
        override val foodTableNotFound = "This table no longer exists"
        override val invalidFoodTableJson = "Invalid JSON format"
        override val noClipboardTableData = "No table data found"
        override val noFoodSelected = "Please select a food first"
        override val noTableSelected = "Please select a table first"

        override val choose = object : FoodStrings.FoodChooseStrings {
            override val title = "Pick Food"
            override val loading = "Loading list..."
            override val error = "Failed to load list, please try again later"
            override val noTableSelected = "Please select a table first"
            override val noAvailableFood = "No available food to pick!"
            override val idle = "Tap Pick to decide what to eat"
            override val query = "Pick"
            override val clear = "Clear"
            override val ignore = "Ignore"
            override val recoverAll = "Restore All"
            override val edit = "Edit"
        }
        override val edit = object : FoodStrings.FoodEditStrings {
            override val title = "Edit List"
            override val createTable = "New Table"
            override val createTableLabel = "Table Name"
            override val renameTable = "Rename Table"
            override val renameTableLabel = "New Table Name"
            override val deleteTable = "Delete Table"
            override val deleteTableMessage = "Are you sure you want to delete this table?"
            override val importTable = "Import Table"
            override val exportTable = "Export Table"
            override val deleteFood = "Delete Food"
            override val deleteFoodMessage = "Are you sure you want to delete this food?"
            override val editFoodNameHint = "Enter name"
            override val editFoodWeightError = "Enter a valid number"
            override val help = "Help"
            override val helpSelectionMessage = "Include: Tap the star to toggle whether a food is included. Unchecked foods will not appear in the random pick pool."
            override val helpDeleteFoodMessage = "Delete food: Swipe left on a food card to reveal the delete button."
            override val helpImportAndExportTableMessage = "Import & Export: Exporting copies the table to your clipboard. Importing reads from your clipboard (make sure you have copied a shared table first)."
            override val helpConfirm = "Got it"
            override val addFood = "Add Food"
            override val save = "Save"
            override val marked = "Include"
            override val selection = "Include"
            override val name = "Name"
            override val weight = "Weight"
        }
    }
    override val websites = object : WebsitesStrings { }
    override val logs = object : LogsStrings {
        override val title = "Logs"
        override val loadError = "Failed to load logs. Please refresh and try again."
        override val refresh = "Refresh"
        override val empty = "No logs yet"
        override val emptyFile = "No logs in this file"
        override fun fileMeta(fileName: String, sizeBytes: Long) =
            if (sizeBytes == 1L) "$fileName · 1 byte" else "$fileName · $sizeBytes bytes"
        override fun recordTitle(number: Int) = "Log #$number"
        override val copyLog = "Copy log"
        override val copySuccess = "Log copied"
    }
    override val settings = object : SettingsStrings {
        override val themeTitle = "Theme"
        override val themeSubtitle = "Choose the theme mode for What To Eat"
        override val themeSystemTitle = "Follow System"
        override val themeSystemDescription = "Switch automatically based on device appearance"
        override val themeLightTitle = "Light Mode"
        override val themeLightDescription = "Always use the light theme"
        override val themeDarkTitle = "Dark Mode"
        override val themeDarkDescription = "Always use the dark theme"
        override val themeUnavailable = "Theme settings are unavailable"
        override val appInfoTitle = "App Info"
        override val aboutTitle = "About"
        override fun version(versionName: String) = "Version: $versionName"
        override val viewLogsTitle = "View Logs"
        override val viewLogsSubtitle = "View error logs saved on this device"
    }
    override val other = object : OtherStrings { }
}