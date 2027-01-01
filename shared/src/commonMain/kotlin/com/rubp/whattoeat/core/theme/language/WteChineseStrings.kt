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
        override val error = "TAT，遇到了一点错误..."
        override val retry = "重试"
        override val back = "返回"
        override val more = "更多"
        override val dismissSnackbar = "关闭提示"
    }
    override val home = object : HomeStrings {
        override val foodChooseTitle = "今天吃什么"
        override val foodChooseSubtitle = "从当前清单中随机抽取一项"
        override val foodChooseButton = "开始抽取"
        override val practicalWebsitesTitle = "实用网站"
        override val practicalWebsitesSubtitle = "查看常用服务与工具入口"
        override val speedTestTitle = "测网速"
        override val speedTestSubtitle = "检查当前校园网络速度"
        override val otherTitle = "其他"
        override val otherSubtitle = "查看其他功能"
    }
    override val food = object : FoodStrings {
        override val deleteFoodSuccess = "删除成功"
        override val ignoreChosenFoodSuccess = "已忽略当前选择食物"
        override val recoverAllSuccess = "已恢复所有被忽略的食物"
        override val clearSelectionSuccess = "已清除当前选择"
        override val exportTableSuccess = "已导出json至剪贴板"
        override val importTableSuccess = "已导入表格"
        override val deleteTableSuccess = "已删除表格"
        override val foodNotFound = "该食物已不存在"
        override val foodTableNotFound = "该表格已不存在"
        override val invalidFoodTableJson = "json格式错误"
        override val noClipboardTableData = "未获取到表格数据"
        override val noFoodSelected = "请先选择一个食物"
        override val noTableSelected = "请先选择一个表格"

        override val choose = object : FoodStrings.FoodChooseStrings {
            override val title = "选择食物"
            override val loading = "正在读取清单…"
            override val error = "清单加载失败，请稍后重试"
            override val noTableSelected = "请先选择一个表格"
            override val noAvailableFood = "没有可供选择的食物！"
            override val idle = "点击查询今天吃什么"
            override val query = "查询"
            override val clear = "清除"
            override val ignore = "忽略"
            override val recoverAll = "恢复全部"
            override val edit = "编辑"
        }
        override val edit = object : FoodStrings.FoodEditStrings {
            override val title = "编辑清单"
            override val createTable = "新建表格"
            override val createTableLabel = "表格名称"
            override val renameTable = "重命名表格"
            override val renameTableLabel = "新的表格名称"
            override val deleteTable = "删除表格"
            override val deleteTableMessage = "确认删除？"
            override val importTable = "导入表格"
            override val exportTable = "导出表格"
            override val deleteFood = "删除食物"
            override val deleteFoodMessage = "确认删除？"
            override val editFoodNameHint = "请输入名称"
            override val editFoodWeightError = "请输入有效数字"
            override val help = "帮助"
            override val helpSelectionMessage = "参选：点击星星可以开关是否选择该食物，未被选择的食物不会进入随机选择列表"
            override val helpDeleteFoodMessage = "删除食物：对食物卡片向左滑动可以看到删除按钮"
            override val helpImportAndExportTableMessage = "导入导出表格：导出表格时，会将内容复制到手机剪贴板上；导入表格时，会从手机剪贴板获取内容（因此您需要确保已经复制了别人发送给您的表格，才能正确导入）"
            override val helpConfirm = "知道了"
            override val addFood = "添加新菜品"
            override val save = "保存"
            override val marked = "参选"
            override val selection = "参选"
            override val name = "名称"
            override val weight = "权重"
        }
    }
    override val websites = object : WebsitesStrings { }
    override val logs = object : LogsStrings {
        override val title = "日志"
        override val loadError = "日志读取失败，请刷新重试"
        override val refresh = "刷新"
        override val empty = "暂无日志"
        override val emptyFile = "此文件暂无日志"
        override fun fileMeta(fileName: String, sizeBytes: Long) = "$fileName · $sizeBytes 字节"
        override fun recordTitle(number: Int) = "日志 $number"
        override val copyLog = "复制日志"
        override val copySuccess = "日志已复制"
    }
    override val settings = object : SettingsStrings {
        override val themeTitle = "主题设置"
        override val themeSubtitle = "选择 What To Eat 的主题模式"
        override val themeSystemTitle = "跟随系统"
        override val themeSystemDescription = "根据设备外观自动切换"
        override val themeLightTitle = "浅色模式"
        override val themeLightDescription = "始终使用浅色主题"
        override val themeDarkTitle = "深色模式"
        override val themeDarkDescription = "始终使用深色主题"
        override val themeUnavailable = "主题设置不可用"
        override val appInfoTitle = "软件信息"
        override val aboutTitle = "关于本程序"
        override fun version(versionName: String) = "版本号：$versionName"
        override val viewLogsTitle = "查看日志"
        override val viewLogsSubtitle = "查看本机保存的错误日志"
    }
    override val other = object : OtherStrings { }
}