package com.rubp.whattoeat.core.theme.language

object WteChineseStrings : WteStrings {
    override val app = object : AppStrings {
        override val homeTab = "首页"
        override val settingsTab = "设置"
        override val fileLoggingUnavailable = "文件日志不可用，本次运行无法保存日志文件，其他功能仍可使用。"
        override val unexpectedErrorTitle = "未预期的错误"
        override val unexpectedErrorMessage = "哦不，遇到了一个未预期的错误或是一个当前无法处理的异常"
        override val gotIt = "知道了"
    }
    override val core = object : CoreStrings {
        override val confirm = "确定"
        override val dismiss = "取消"
        override val save = "保存"
        override val retry = "重试"
        override val back = "返回"
        override val more = "更多"
        override val dismissSnackbar = "关闭提示"
    }
    override val home = object : HomeStrings { }
    override val food = object : FoodStrings { }
    override val websites = object : WebsitesStrings { }
    override val logs = object : LogsStrings { }
    override val settings = object : SettingsStrings { }
    override val other = object : OtherStrings { }
}