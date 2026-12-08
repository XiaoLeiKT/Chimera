# Chimera · 缝合怪

![logo](src/main/resources/logo.png)

> 缝合怪？缝合怪！

**Chimera** 是一个 Minecraft **1.21.1 NeoForge** 饰品模组，把各种角色与游戏的能力「缝」进一件件饰品里。
每件饰品都有独立的触发条件、冷却与视觉表现，支持与队友、宠物联动。

---

## 特性

| 类别 | 内容 |
|---|---|
| 饰品数量 | **137+** 件，分为 basic / intermediate / advanced |
| 玩法 | 攻击触发、光环增益、召唤忆灵、护盾、治疗、穿甲、真实伤害、暴击体系 |
| 团队联动 | 「队友」判定包含玩家、自己的宠物、队友的宠物 |
| 属性面板 | 按 **I** 打开，显示 10 项实时数值 |
| 自定义界面 | 键位提示会跟随你的按键设置自动变化 |
| 物品 | 护甲维修包（铁 / 金 / 钻石 / 下界合金） |

## 环境要求

| 项目 | 版本 |
|---|---|
| Minecraft | 1.21.1 |
| NeoForge | 21.1.251+ |
| Curios API | 9.5.1+ （必需） |
| Java | 21 |

## 安装

1. 安装 Minecraft 1.21.1 + NeoForge 21.1.251 或更高；
2. 将 [Curios API](https://www.curseforge.com/minecraft/mc-mods/curios) 放入 `mods`；
3. 将 `chimera-<version>.jar` 放入 `mods`；
4. 启动游戏。

## 按键

| 按键 | 功能 | 说明 |
|---|---|---|
| **I** | 打开属性面板 | 同时打开物品栏 |
| **C** | 技能长按键一 | 配合右键使用 |
| **X** | 技能长按键二 | 配合右键使用 |
| **P** | 激活技能 | |

> 所有按键都可以在「选项 → 控制」中修改，物品说明里的提示会同步变化。

## 构建

```bash
# Windows
gradlew.bat build

# macOS / Linux
./gradlew build
```

产物：`build/libs/chimera-<version>.jar`

## 项目结构

```
src/main/java/com/xiaoleikt/chimera/
├── Chimera.java           # 主类：全部事件监听与玩法逻辑
├── ModEffects.java        # 状态效果注册
├── ModDataComponents.java  # 数据组件（能量、层数等）
├── ModAttachments.java    # 持久化数据
├── ModGameRules.java
├── item/                  # 饰品与工具类物品
├── items/                 # 维修包等消耗品
├── client/                # 属性面板、按键、提示
├── network/               # 网络包
└── skill/                 # 主动技能
```

开发规范见 [DEV_RULES.md](DEV_RULES.md) 与 [LANG_SECTIONS.md](LANG_SECTIONS.md)。

## 自检脚本

提交前可运行：

```powershell
powershell -NoProfile -ExecutionPolicy Bypass -File .\check-damage-paths.ps1
```

会检查伤害管线、防递归保护与物品资源完整性。

## 许可

[MIT](LICENSE) © 2026 XiaoLeiKT

## 致谢

- [NeoForge](https://neoforged.net/) 与 [ModDevGradle](https://github.com/neoforged/ModDevGradle)
- [Curios API](https://github.com/TheIllusiveC4/Curios)
- 所有提供反馈与测试建议的玩家
