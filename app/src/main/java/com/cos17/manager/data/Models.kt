package com.cos17.manager.data

/**
 * 已授权的超级用户应用信息。
 */
data class SuperUserApp(
    val name: String,
    val packageName: String,
    val granted: Boolean
)

/**
 * 模块信息。
 */
data class ModuleInfo(
    val name: String,
    val version: String,
    val enabled: Boolean
)