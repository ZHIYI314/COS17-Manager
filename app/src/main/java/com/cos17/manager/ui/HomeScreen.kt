package com.cos17.manager.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cos17.manager.data.ModuleInfo
import com.cos17.manager.data.SuperUserApp

/**
 * ColorOS 17 风格管理器主界面。
 *
 * 版块结构与原有功能保持一致：
 * 1. 头部卡片（超级用户开关）
 * 2. 内核状态卡片
 * 3. 超级用户列表
 * 4. 模块列表
 * 5. 设置项
 */
@Composable
fun HomeScreen() {
    val palette = LocalCos17Palette.current

    var suEnabled by remember { mutableStateOf(true) }
    val suApps = remember {
        mutableStateOf(
            listOf(
                SuperUserApp("示例应用", "com.example.app", true)
            )
        )
    }
    val modules = remember {
        mutableStateOf(
            listOf(
                ModuleInfo("示例模块", "1.0.0", true)
            )
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(palette.background)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Spacer(Modifier.height(24.dp))

        HeaderCard(suEnabled = suEnabled, onToggle = { suEnabled = it })
        StatusCard()
        SectionTitle("超级用户")
        SuperUserList(apps = suApps.value)
        SectionTitle("模块")
        ModuleList(modules = modules.value)
        SectionTitle("设置")
        SettingsCard()

        Spacer(Modifier.height(24.dp))
    }
}

/**
 * 顶部渐变卡片：显示应用名称与超级用户总开关。
 */
@Composable
private fun HeaderCard(suEnabled: Boolean, onToggle: (Boolean) -> Unit) {
    val palette = LocalCos17Palette.current

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(
                Brush.linearGradient(
                    listOf(CosBlue, Color(0xFF3FA0FF))
                )
            )
            .padding(horizontal = 20.dp, vertical = 22.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "COS17 Manager",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    text = if (suEnabled) "超级用户已启用" else "超级用户已停用",
                    fontSize = 13.sp,
                    color = Color(0xCCFFFFFF)
                )
            }
            Switch(
                checked = suEnabled,
                onCheckedChange = onToggle,
                colors = SwitchDefaults.colors(
                    checkedThumbColor = CosBlue,
                    checkedTrackColor = Color.White,
                    uncheckedThumbColor = Color.White,
                    uncheckedTrackColor = Color(0x66FFFFFF),
                    uncheckedBorderColor = Color.Transparent
                )
            )
        }
    }
}

/**
 * 内核状态卡片。
 */
@Composable
private fun StatusCard() {
    val palette = LocalCos17Palette.current

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(palette.surface)
            .padding(horizontal = 18.dp, vertical = 18.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(42.dp)
                .clip(CircleShape)
                .background(palette.blueContainer),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "✓",
                color = CosBlue,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }
        Spacer(Modifier.width(14.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = "内核状态",
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium,
                color = palette.textPrimary
            )
            Spacer(Modifier.height(3.dp))
            Text(
                text = "已安装支持的内核",
                fontSize = 13.sp,
                color = palette.textSecondary
            )
        }
        StatusBadge(
            active = true,
            activeText = "正常",
            inactiveText = "异常"
        )
    }
}

/**
 * 状态徽标。
 */
@Composable
private fun StatusBadge(active: Boolean, activeText: String, inactiveText: String) {
    val bg = if (active) CosSuccess.copy(alpha = 0.12f) else CosError.copy(alpha = 0.12f)
    val fg = if (active) CosSuccess else CosError

    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(10.dp))
            .background(bg)
            .padding(horizontal = 10.dp, vertical = 5.dp)
    ) {
        Text(
            text = if (active) activeText else inactiveText,
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium,
            color = fg
        )
    }
}

/**
 * 分组标题。
 */
@Composable
private fun SectionTitle(title: String) {
    val palette = LocalCos17Palette.current

    Text(
        text = title,
        fontSize = 13.sp,
        fontWeight = FontWeight.Medium,
        color = palette.textSecondary,
        modifier = Modifier.padding(start = 6.dp, top = 6.dp)
    )
}

/**
 * 超级用户列表。
 */
@Composable
private fun SuperUserList(apps: List<SuperUserApp>) {
    val palette = LocalCos17Palette.current

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(palette.surface)
    ) {
        apps.forEachIndexed { index, app ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(palette.blueContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = app.name.take(1),
                        color = CosBlue,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
                Spacer(Modifier.width(14.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = app.name,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Medium,
                        color = palette.textPrimary
                    )
                    Spacer(Modifier.height(3.dp))
                    Text(
                        text = app.packageName,
                        fontSize = 12.sp,
                        color = palette.textSecondary
                    )
                }
                StatusBadge(
                    active = app.granted,
                    activeText = "已授权",
                    inactiveText = "未授权"
                )
            }
            if (index != apps.lastIndex) {
                CosDivider()
            }
        }
    }
}

/**
 * 模块列表。
 */
@Composable
private fun ModuleList(modules: List<ModuleInfo>) {
    val palette = LocalCos17Palette.current

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(palette.surface)
    ) {
        modules.forEachIndexed { index, module ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp, vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = module.name,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium,
                    color = palette.textPrimary,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = module.version,
                    fontSize = 12.sp,
                    color = palette.textTertiary
                )
                Spacer(Modifier.width(10.dp))
                StatusBadge(
                    active = module.enabled,
                    activeText = "已启用",
                    inactiveText = "已停用"
                )
            }
            if (index != modules.lastIndex) {
                CosDivider()
            }
        }
    }
}

/**
 * 设置项列表。
 */
@Composable
private fun SettingsCard() {
    val palette = LocalCos17Palette.current
    val items = listOf("关于", "主题", "常用设置")

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(palette.surface)
    ) {
        items.forEachIndexed { index, item ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp, vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = item,
                    fontSize = 15.sp,
                    color = palette.textPrimary,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = "›",
                    fontSize = 18.sp,
                    color = palette.textTertiary
                )
            }
            if (index != items.lastIndex) {
                CosDivider()
            }
        }
    }
}

/**
 * ColorOS 17 风格分割线。
 */
@Composable
private fun CosDivider() {
    val palette = LocalCos17Palette.current

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 18.dp)
            .height(0.5.dp)
            .background(palette.divider)
    )
}
