package com.rubp.whattoeat.feature.websites.model

import com.composables.icons.materialicons.MaterialIcons
import com.composables.icons.materialicons.filled.Search
import com.composables.icons.materialicons.filled.Add_task
import com.composables.icons.materialicons.filled.Filter
import com.composables.icons.materialicons.filled.Network_cell
import com.composables.icons.materialicons.filled.Public
import com.composables.icons.materialicons.filled.Saved_search
import com.composables.icons.materialicons.outlined.Account_balance
import whattoeat.shared.generated.resources.Res
import whattoeat.shared.generated.resources.bilibili

val practicalWebsites = listOf(
    WebsiteItem(
        title = { it.ehallTitle },
        subtitle = { it.ehallSubtitle },
        url = "https://ehall.xidian.edu.cn/",
        iconSource = MaterialIcons.Outlined.Account_balance
    ),
    WebsiteItem(
        title = { it.electricityTitle },
        subtitle = { it.electricitySubtitle },
        url = "https://ignypt.xidian.edu.cn/revenueH5/mainPage",
        iconSource = MaterialIcons.Filled.Public
    ),
    WebsiteItem(
        title = { it.laborEducationTitle },
        subtitle = { it.laborEducationSubtitle },
        url = "https://xgxt.xidian.edu.cn/xsfw/sys/ldjyappxidian/*default/index.do#/wdjykc",
        iconSource = MaterialIcons.Filled.Search
    ),
    WebsiteItem(
        title = { it.cetTitle },
        subtitle = { it.cetSubtitle },
        url = "http://cet-bm.neea.edu.cn",
        iconSource = MaterialIcons.Filled.Add_task
    ),
    WebsiteItem(
        title = { it.courseSelectionTitle },
        subtitle = { it.courseSelectionSubtitle },
        url = "http://xk.xidian.edu.cn",
        iconSource = MaterialIcons.Filled.Filter
    ),
    WebsiteItem(
        title = { it.socialPracticeTitle },
        subtitle = { it.socialPracticeSubtitle },
        url = "https://jinshuju.com/f/Yc2cNy/s/tAkU85",
        iconSource = MaterialIcons.Filled.Saved_search
    ),
    WebsiteItem(
        title = { it.bilibiliTitle },
        subtitle = { it.bilibiliSubtitle },
        url = "https://www.bilibili.com/",
        iconSource = Res.drawable.bilibili
    ),
    WebsiteItem(
        title = { it.ipCheckTitle },
        subtitle = { it.ipCheckSubtitle },
        url = "https://ping0.cc/",
        iconSource = MaterialIcons.Filled.Network_cell
    )
)
