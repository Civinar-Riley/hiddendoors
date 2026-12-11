<div align="center">

# 🚪 隐秘的门（Hidden Doors）

**一个 NeoForge 1.21.1 模组：两个白板隐藏门，Shift+右键任意方块即可伪装成它的外观 · 只有两个物品 · 贴图与源方块同源无自建色差**

[![License](https://img.shields.io/badge/license-MIT-blue?style=flat-square)](LICENSE)
![Version](https://img.shields.io/badge/version-1.0.0-green?style=flat-square)
![Minecraft](https://img.shields.io/badge/Minecraft-1.21.1-orange?style=flat-square)
![NeoForge](https://img.shields.io/badge/NeoForge-21.1.x-red?style=flat-square)
![Build](https://img.shields.io/badge/build-Gradle%20passing-brightgreen?style=flat-square)

[项目简介](#-项目简介) · [界面预览](#-界面预览) · [功能特性](#-功能特性) · [快速上手](#-快速上手) · [安装](#-安装) · [使用指南](#-使用指南) · [仓库结构](#-仓库结构) · [常见问题](#-常见问题) · [版本历史](#-版本历史) · [声明与授权](#-声明与授权) · [致谢](#-致谢)

</div>

---

## 📖 项目简介

隐秘的门是一个 Minecraft 1.21.1 / NeoForge 模组，解决现有隐藏门模组的两类问题：贴图与原版方块对不上、以及每种方块都要新建一个物品。

- **只有两个物品**：隐秘的门、隐秘的活板门；不存在"每种方块一个门"的注册爆炸。
- **运行时换皮**：Shift+右键一个完整方块，把它的方块 ID 写进物品数据组件；放置后门/活板门渲染为那个方块的外观。可反复右键更换，不需要新物品。
- **贴图零色差**：直接复用源方块烘焙后的模型与贴图，不生成、不重绘、不带自己的贴图。
- **行为沿用原版**：门与活板门的方块类继承原版 `DoorBlock` / `TrapDoorBlock`，右键、红石、碰撞、铰链逻辑一致。
- **可选兼容**：JEI 通过标准配方读取；ProjectE 不主动定价；Jade 集成可选且可在 Jade 设置中关闭。

## 📷 界面预览

仓库中包含两张物品空白模板贴图（未捕获方块时的图标）；捕获方块后，手持图标会切换为源方块的外观。

<div align="center">

<img src="./src/main/resources/assets/hiddendoors/textures/item/blank_door.png" width="96" alt="隐秘的门空白模板图标">
<img src="./src/main/resources/assets/hiddendoors/textures/item/blank_trapdoor.png" width="96" alt="隐秘的活板门空白模板图标">

*左：隐秘的门空白图标　右：隐秘的活板门空白图标（俯视舱盖）*

</div>

## ✨ 功能特性

### 入口一 · 物品与交互

| 特性 | 说明 |
| :--- | :--- |
| 🚪 两个白板物品 | 隐秘的门、隐秘的活板门；初始显示空白模板图标。 |
| 🖱️ Shift+右键捕获 | 手持白板 Shift+右键完整立方体方块，写入其方块 ID；可反复改。 |
| 🧱 只捕获合适方块 | 完整立方体、有碰撞；排除空气、流体、屏障、命令方块、结构方块及本模组方块。 |
| 🖼️ 已放置与手持同步 | 放置后的门/活板门和手里的物品图标都变为源方块外观。 |
| 🧱 破坏掉落空白 | 敲掉后掉落空白隐藏门/活板门，外观清空，需重新捕获。 |

### 入口二 · 方块行为与获取

| 特性 | 说明 |
| :--- | :--- |
| 🔑 原版门行为 | 继承原版 `DoorBlock` / `TrapDoorBlock`：右键开关、红石信号、压力板等。 |
| 🧾 两格门只存下半 | 源方块 ID 只存下半格 BlockEntity，上半格通过 `HALF` 属性关联，敲任意一半只掉一个空白物品。 |
| ⚒️ 1:1 转化配方 | 工作台上 1 个任意原版门 → 1 个白板隐秘门；1 个任意原版活板门 → 1 个白板隐秘活板门。 |
| 🎨 独立创造标签页 | "隐秘的门"标签页，含两个白板物品。 |

### 入口三 · 兼容与验证

| 特性 | 说明 |
| :--- | :--- |
| 🔍 JEI | 两条转化配方是标准无序配方，JEI 自动读取来源/用途；不写专属插件、不设为依赖。 |
| ⚗️ ProjectE | 不主动提供 EMC、不接 API；ProjectE 仍可能从配方推导价值，不承诺"无 EMC"。 |
| 👁️ Jade | 可选编译依赖 + 独立插件类；看向已放置的门显示"伪装：XX方块"一行；在 Jade 插件设置中可关。 |

## 🚀 快速上手

1. 下载 Releases 中的 `hiddendoors-1.0.0.jar`，放进游戏目录的 `mods/`。
2. 启动安装好 NeoForge 21.1.x 的 Minecraft 1.21.1 客户端，主菜单确认模组列表出现 "Hidden Doors"。
3. 创造模式从"隐秘的门"标签页拿一个隐秘的门。
4. Shift+右键任意完整方块（如石头、草方块、木板），看到物品名悬浮提示出现 `外观：minecraft:stone` 即捕获成功。
5. 像放原版门一样把它放在地上，看到门显示为石头的纹理即成功。

## 📦 安装

**环境要求**

- Minecraft `1.21.1`（版本范围 `[1.21.1,1.22)`，来源：`gradle.properties`）
- NeoForge `21.1.x`（构建用 `21.1.252`，声明范围 `[21.1.0,)`，来源：`gradle.properties` / `neoforge.mods.toml`）
- Java 21（来源：`build.gradle` 的 `java.toolchain`）

**安装步骤**

1. 从本仓库 Releases 下载 `hiddendoors-1.0.0.jar`。
2. 把它复制到 Minecraft 实例的 `mods/` 目录。
3. 选择 NeoForge 1.21.1 配置启动；模组列表应出现 "Hidden Doors"。
4. 多人游戏：服务端也需安装该 jar；客户端与服务端 modid 均为 `hiddendoors`。

> ⚠️ **版本必须匹配**：模组声明只兼容 Minecraft 1.21.1 与 NeoForge 21.1.x，其他版本不会加载。
> ⚠️ **Jade 是可选的**：没装 Jade 时模组正常加载，只是没有 Jade 伪装信息。
> ⚠️ **本仓库尚未发布 Release**：当前代码构建产物在 `build/libs/hiddendoors-1.0.0.jar`，Releases 页面以实际发布为准。

## 🧭 使用指南

| 场景 | 操作 |
| :--- | :--- |
| **生存模式获得白板** | 工作台上放 1 个原版门（无序）合成 1 个隐秘的门；活板门同理用原版活板门。 |
| **伪装成某个方块** | 手持白板，Shift+右键目标方块；悬浮提示显示 `外观：<方块 ID>` 即成功。 |
| **换外观** | 对另一个方块重复 Shift+右键，无需新物品。 |
| **放置与开关** | 像原版门/活板门一样右键放置、右键开关、接红石。 |
| **拆回** | 破坏后掉落空白隐藏门/活板门，外观丢失。 |
| **查看伪装信息** | 装 Jade 并启用后，看向已放置的门显示"伪装：XX方块"；在 Jade 设置中可关闭。 |

## 📁 仓库结构

```text
hiddendoors/
├── PLAN.md                          # 设计计划规范与实现清单
├── LICENSE                          # MIT 协议
├── build.gradle                     # ModDevGradle 构建脚本
├── gradle.properties                # 版本与模组元数据
├── settings.gradle                  # Gradle 仓库配置
├── src/main/
│   ├── java/com/civinar/hiddendoors/
│   │   ├── HiddenDoors.java         # 模组入口，注册各部件
│   │   ├── block/                   # 门、活板门方块与 BlockEntity
│   │   ├── client/                  # 客户端动态模型与模型数据
│   │   ├── integration/jade/        # 可选 Jade 插件与 provider
│   │   ├── item/CaptureItem.java    # Shift+右键捕获逻辑
│   │   └── registry/                # 物品、方块、BlockEntity、数据组件、标签页
│   ├── resources/
│   │   ├── assets/hiddendoors/      # 语言文件、blockstate、物品模型、空白图标
│   │   └── data/hiddendoors/recipe/ # 两条 1:1 转化配方
│   └── templates/META-INF/neoforge.mods.toml  # 模组元数据模板
└── .gitignore                       # 忽略 Gradle 构建产物与运行环境
```

## ❓ 常见问题

**Q：为什么 Shift+右键石头可以，草方块却不行？**
A：草方块本身在捕获范围内（完整立方体、有碰撞、无 BlockEntity、非流体）。若外观未显示，属渲染端问题；当前版本已改用 `getBlockModelShaper().getBlockModel(state)` 取模型，覆盖草方块的 multipart 模型（含积雪变体）。如仍异常，请带复现步骤提 Issue。

**Q：能捕获玻璃、台阶、栅栏吗？**
A：不能。捕获过滤只接受 `canOcclude()` 为真的完整立方体；玻璃、台阶、栅栏、流体等被排除，以保证外观稳定。

**Q：门被敲掉后伪装还在吗？**
A：不在。按设计破坏掉落空白隐藏门/活板门，需要重新 Shift+右键捕获。

**Q：ProjectE 里这些物品有 EMC 吗？**
A：模组不主动提供 EMC，也不承诺没有；ProjectE 可能从转化配方推导价值，请以实际安装后的游戏内查询为准。

**Q：没装 Jade 会崩溃吗？**
A：不会。Jade 集成在独立类里并通过 `@WailaPlugin` 由 Jade 发现；未安装 Jade 时这些类不参与加载。Jade 的显示开关在 Jade 插件设置中。

**Q：为什么门看起来是源方块的完整立方体，而不是原版门的形状？**
A：当前实现直接复用源方块的烘焙模型，因此是方块堆叠外观，开关门时视觉不变。按原版门形状重映射 UV 是后续计划，尚未实现。

## 🕘 版本历史

<details>
<summary>展开查看历史版本</summary>
<br>

| 版本 | 更新内容 |
| :--- | :--- |
| 1.0.0 | 初始版本：两个白板隐藏门、Shift+右键捕获、动态外观、1:1 配方、独立标签页、可选 Jade 集成；修复草方块等 multipart 方块外观与活板门图标。 |

</details>

> 版本号来自 `gradle.properties`；无 git tag，按版本常量记录。

## 📜 声明与授权

本项目采用 MIT 协议，详见 [LICENSE](LICENSE)。版权归仓库作者所有。模组名称"隐秘的门 / Hidden Doors"及注册 ID `hiddendoors` 随本项目使用。

## 🙏 致谢

- Minecraft 与 NeoForge 开发团队提供的模组开发环境。
- [Jade](https://github.com/Snownee/Jade)：可选的信息栏显示集成。
- [NeoForge 文档与 MDK](https://neoforged.net/)：工程配置参考。
