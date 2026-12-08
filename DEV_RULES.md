# Chimera 开发规则（新饰品必须遵守）

> 目标：避免新饰品出现"吃不到增伤""穿甲无效""效果残留""队友不算宠物"等问题。
> 每次新增/修改饰品后，运行自检脚本：
>
> ```powershell
> powershell -NoProfile -ExecutionPolicy Bypass -File .\check-damage-paths.ps1
> ```

## 1. 伤害必须走统一入口

| 场景 | 必须使用 |
|---|---|
| 普通伤害（受护甲减免） | `hurtThroughArmor(target, 数值, player)` |
| 指定穿透比例的伤害 | `hurtThroughArmorWithPen(target, 数值, 穿透, player)` |
| 真实伤害（完全无视护甲） | `dealTrueDamage(target, 数值, player)` |

**禁止**直接写 `target.hurt(...)`：那样不会经过增伤/穿甲处理。

真实伤害使用 `chimera:true_damage`（已加入 `bypasses_armor` 标签），
所以穿透类逻辑会自动跳过它。

## 2. 新增"造成的伤害提高 X%"效果

只需要在 `Chimera.buffDamageMultiplier(LivingEntity)` 里加一行：

```java
if (attacker.hasEffect(ModEffects.你的效果)) mult *= 1.25f;
```

它同时作用于：普通攻击 + 所有技能伤害（因为技能伤害走同一事件链）。

## 3. 新增"无视 X% 护甲"

1. 在对应的 `LivingIncomingDamageEvent` 处理器里处理；
2. 处理器开头必须加：

```java
if (event.getSource().is(DamageTypeTags.BYPASSES_ARMOR)) return;
```

否则会对真实伤害重复计算穿透。

## 4. "队友"一律包含宠物

| 用途 | 使用 |
|---|---|
| 判断"某生物是否算作队友" | `isAllyAttacker(owner, entity)` |
| 遍历队友（治疗/上 buff） | `getAllies(owner, radius)` |

`getAllies` 已包含自己名下的驯服生物；`isAllyAttacker` 包含队友的宠物。
**只有明确要求"仅玩家"时才排除宠物。**

## 5. 攻击触发类监听必须防递归

任何 `LivingDamageEvent.Post` 处理器，第一行必须：

```java
if (isSkillDamage()) return;
```

否则技能伤害会再次触发该监听，造成无限递归（游戏卡死）。

## 6. 效果必须能清理

临时效果（无限时长状态、属性修饰符）必须：

- 记录在佩戴者的 `persistentData`（如 `xxx_target` / `xxx_owner`）
- 在"未佩戴"分支里移除效果 + 属性修饰符 + 清除记录

参考实现：`onGritTick`、`onWingsTick`、`onConstanceAttack`。

## 7. 物品资源清单（每件新饰品）

| 资源 | 路径 |
|---|---|
| 注册 | `Moditems.java`（`ITEMS.register("advanced/xxx"`） |
| 模型 | `assets/chimera/models/item/advanced/xxx.json` |
| 贴图 | `assets/chimera/textures/item/advanced/xxx.png` |
| 配方 | `data/chimera/recipe/xxx.json` |
| 标签 | `data/curios/tags/item/charm.json` |
| 创造页 | `ModCreativeModeTabs.java` |
| 中文/英文名 | `lang/zh_cn.json`、`lang/en_us.json` |
| 效果贴图 | `assets/chimera/textures/mob_effect/<effect>.png` |

自检脚本会验证以上全部内容。

## 8. 文案规范

| 规则 | 示例 |
|---|---|
| 持续时间写"持续N秒" | 持续15秒 |
| 冷却写"冷却N秒" | 冷却75秒 |
| 不写实现说明（粒子、护甲减免等） | 错误：`（通过护甲减免）` |
| 物品名用「」包裹 | 佩戴「心眼（真）」时 |
| 键位写"X键"（便于动态替换） | 按住C键+右键 |

## 9. 贴图规范

**统一使用官方原图 → 最近邻缩放 + alpha 阈值化 → 64×64。**

| 规则 | 说明 |
|---|---|
| 尺寸 | **64×64**（兼顾清晰度与体积） |
| 缩放算法 | **NEAREST（最近邻）**，禁止双线性/双三次 |
| 边缘处理 | **alpha 阈值化**：≥128 → 255，<128 → 0（消除半透明糊边） |
| 路径 | `assets/chimera/textures/item/<分类>/<物品id>.png` |
| 命名 | 必须与物品 id 一致，例：`items/netherite_armor_repair_kit.png` |

### 转换工具

```powershell
python tools/pack-texture.py "D:\Minecraft-Mod\原图" --size 64
```

输出到 `原图\压缩后的图片\<原名>.png`，可直接改名后放进 `textures/item/**`。

### 历史素材说明

2026-12 之前的 137 张旧贴图仍为 32×32（双线性压缩版），存在轻微糊边；
新素材一律按本规范生成 64×64。后续可按需逐步替换旧贴图。
