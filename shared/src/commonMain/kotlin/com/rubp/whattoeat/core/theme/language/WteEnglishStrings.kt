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
    override val food = object : FoodStrings { }
    override val websites = object : WebsitesStrings { }
    override val logs = object : LogsStrings { }
    override val settings = object : SettingsStrings { }
    override val other = object : OtherStrings { }
}