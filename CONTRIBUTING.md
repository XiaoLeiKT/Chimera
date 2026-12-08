# 贡献指南

欢迎提交 Issue 与 Pull Request。

## 提交 Issue

请尽量包含：

1. 游戏版本、NeoForge 版本、Curios 版本
2. 完成的复现步骤
3. 期望结果与实际结果
4. `logs/latest.log` 中相关片段（搜索 `Exception` 或 `ERROR`）

## 提交 PR

1. Fork 后从 `main` 拉分支（如 `feat/xxx`）
2. 遵循 [DEV_RULES.md](DEV_RULES.md) 的伤害管线与效果清理规则
3. 新增文本时遵循 [LANG_SECTIONS.md](LANG_SECTIONS.md) 的分区规范
4. 提交前运行自检：

   ```powershell
   powershell -NoProfile -ExecutionPolicy Bypass -File .\check-damage-paths.ps1
   ```

5. 确保 `gradlew build` 通过

## 代码风格

- Java 21，4 空格缩进
- 事件监听命名：`on<功能><时机>`（如 `onCurioRemovalCleanup`）
- 新增饰品需同时提交：注册、模型、贴图、配方、标签、创造页、中英文名
