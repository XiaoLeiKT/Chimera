# Chimera 语言文件分区规范（lang/zh_cn.json、lang/en_us.json）

> 两个语言文件必须保持**相同的分区顺序**，分区之间用一个空行隔开。
> 新增条目一律写进对应分区，不要随处追加。

| 分区 | 内容 | 键前缀示例 |
|---|---|---|
| 1 | **所有饰品/武器装备的名称**（按 basic → intermediate → advanced 顺序） | `item.chimera.basic.*`、`item.chimera.advanced.*` |
| 2 | **items 文件夹物品的名称** | `item.chimera.items.*` |
| 3 | 材料类物品名称（天赋核心等） | `item.chimera.basic.talent_core` |
| 4 | 创造页标题 + **全部 tooltip**（饰品的说明文本，按物品顺序） | `itemGroup.chimera_tab`、`tooltip.chimera.*` |
| 5 | items 文件夹物品的 tooltip | `tooltip.chimera.repair_kit.*` |
| 6 | 材料类物品 tooltip | `tooltip.chimera.talent_core` |
| 7 | **状态效果名称** | `effect.chimera.*` |
| 8 | 游戏规则 | `gamerule.*` |
| 9 | Curios 相关 | `curios.*` |
| 10 | 实体名 | `entity.chimera.*` |
| 11 | 其余创造页标题（材料页、物品页） | `itemGroup.chimera_materials_tab`、`itemGroup.chimera_item_tab` |
| 12 | 按键绑定 | `key.chimera.*` |
| 13 | 配置界面 | `chimera.configuration.*` |

## 新增物品时的写法

1. **名称**：写进分区 1（或 2，取决于物品所在文件夹）
2. **tooltip**：紧跟在同分区末尾（饰品写分区 4 末尾；items 写分区 5 末尾）
3. **效果名**：写分区 7 末尾
4. **创造页**：新标签写分区 11 末尾
5. **按键**：写分区 12，注意 `skill_hold_1` / `skill_hold_2` 的字母序（决定界面顺序）

## 注意

- JSON 不允许注释，**分区靠空行区分**，不要删除这些空行
- 每条末尾的逗号、最后一条不带逗号，必须保持合法 JSON
- 中英文分区结构必须一致（条目数可以不同，但分区顺序相同）
