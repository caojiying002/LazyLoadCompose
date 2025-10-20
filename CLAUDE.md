# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## 项目概述

LazyLoadCompose 是一个基于 Jetpack Compose 的 Android 应用项目，使用 Kotlin 作为主要开发语言。项目采用现代 Android 开发工具链和架构。

## 构建和运行命令

### 构建项目
```bash
# 清理并构建整个项目
./gradlew clean build

# 仅构建 debug 版本
./gradlew assembleDebug

# 构建 release 版本
./gradlew assembleRelease
```

### 运行应用
```bash
# 安装并运行 debug 版本到连接的设备/模拟器
./gradlew installDebug
```

### 测试
```bash
# 运行所有单元测试
./gradlew test

# 运行所有 instrumented 测试（需要连接设备或模拟器）
./gradlew connectedAndroidTest

# 运行单个测试类
./gradlew test --tests com.example.compose.lazyload.ExampleUnitTest

# 运行单个测试方法
./gradlew test --tests com.example.compose.lazyload.ExampleUnitTest.specific_test_method
```

### 代码检查
```bash
# Kotlin lint 检查
./gradlew lint

# 查看 lint 报告
./gradlew lintDebug
```

## 技术栈

- **最小 SDK**: 24 (Android 7.0)
- **目标 SDK**: 36
- **Kotlin 版本**: 2.0.21
- **Android Gradle Plugin**: 9.0.0-alpha11
- **Compose BOM**: 2024.09.00
- **Java 版本**: 11

## 项目架构

### 包结构
- `com.example.compose.lazyload` - 主包名
  - `ui.theme` - Compose 主题相关代码（颜色、类型、主题定义）
  - `MainActivity.kt` - 应用主 Activity

### 依赖管理
项目使用 Gradle Version Catalog 管理依赖，配置文件位于 `gradle/libs.versions.toml`。所有依赖版本统一在此文件中声明。

### Compose 架构
- 使用 Material3 作为 UI 组件库
- 启用 Edge-to-Edge 显示
- Compose 功能通过 `buildFeatures.compose = true` 启用
- 使用 Kotlin Compose Compiler Plugin

## 开发注意事项

### 文件编码
项目配置了 UTF-8 编码（见 `gradle.properties`），所有代码文件应使用 UTF-8 编码以避免中文等非 ASCII 字符乱码。

### Compose 开发
- 优先使用 Composable 函数而非传统 View 系统
- 为 Composable 提供 `@Preview` 注解以支持预览功能
- 遵循 Compose 的单向数据流原则
- State 管理应遵循 Compose 最佳实践

### UI风格约定
- 🎨 **国内APP风格优先**：本项目面向国内用户，UI风格应参考国内主流APP，而非Material Design
- ⚠️ **限制Material组件使用**：
    - ✅ 允许使用骨架级Material组件（如Scaffold、LazyColumn等不影响视觉的基础组件）
    - ❌ 避免使用有明显Material风格的组件（如FloatingActionButton、Material Card的elevation等）
    - ❌ 禁用默认的水波纹点击效果（ripple effect）
- 🎯 **使用Foundation组件**：优先使用`androidx.compose.foundation`包中的基础组件
    - 使用`Box`、`Column`、`Row`等布局组件
    - 使用`Canvas`、`Shape`自定义绘制和外观
    - 使用`Modifier.clickable(indication = null)`移除点击水波纹
- ♿ **无障碍规范**：
    - ✅ **必须添加 `role` 参数**：所有使用 `Modifier.clickable` 的地方必须指定合适的 `role` 参数
    - 示例：`Modifier.clickable(indication = null, interactionSource = remember { MutableInteractionSource() }, role = Role.Button) { onClick() }`

### ProGuard
Release 版本当前未启用代码混淆（`isMinifyEnabled = false`），如需启用需配置 `proguard-rules.pro`。

### 代码风格
项目使用 Kotlin 官方代码风格（`kotlin.code.style=official`）。

## 测试策略

- **单元测试**: 位于 `app/src/test/java`，使用 JUnit 4
- **UI 测试**: 位于 `app/src/androidTest/java`，使用 Compose UI Test 和 Espresso
- 测试依赖通过 Compose BOM 统一版本管理

## 常见开发任务

### 添加新的 Compose Screen
1. 在 `com.example.compose.lazyload` 包下创建对应的 Composable 函数
2. 如需导航，考虑添加 Navigation Compose 依赖
3. 为新 Screen 添加 `@Preview` 注解便于预览

### 添加新依赖
1. 在 `gradle/libs.versions.toml` 的 `[versions]` 部分添加版本号
2. 在 `[libraries]` 部分声明依赖
3. 在 `app/build.gradle.kts` 中使用 `implementation(libs.xxx)` 引用

### 修改主题
- 颜色定义：`ui/theme/Color.kt`
- 类型系统：`ui/theme/Type.kt`
- 主题组合：`ui/theme/Theme.kt`
