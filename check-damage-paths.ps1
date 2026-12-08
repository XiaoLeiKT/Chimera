# Chimera 伤害管线自检脚本
# 用法：在项目根目录执行  pwsh -File .\check-damage-paths.ps1
#
# 检查目标：避免新饰品"吃不到增伤/穿甲"或被漏掉的伤害路径
#   1. 裸的 .hurt(...) 调用：只允许辅助函数里的 4 种合法伤害源
#   2. 无 credit 的 hurtThroughArmor(x, y)：吃不到增伤
#   3. 攻击触发监听是否都加了 isSkillDamage() 防递归保护
#   4. 每件 advanced 饰品的资源是否齐全（模型/贴图/配方/标签/创造页/中英名）

$ErrorActionPreference = 'Stop'
$root = Split-Path -Parent $MyInvocation.MyCommand.Path
$java = Join-Path $root 'src\main\java\com\xiaoleikt\chimera\Chimera.java'
$items = Join-Path $root 'src\main\java\com\xiaoleikt\chimera\item\Moditems.java'
$tab = Join-Path $root 'src\main\java\com\xiaoleikt\chimera\item\ModCreativeModeTabs.java'
$res = Join-Path $root 'src\main\resources'

$lines = Get-Content $java
$problems = @()

# ---- 1. 裸 .hurt( 检查（按伤害源白名单）----
$allowed = @(
    'DamageTypes.MOB_ATTACK',      # 辅助函数内部：过护甲伤害
    '.magic()',                     # 辅助函数内部 / 反伤
    'playerAttack(credit)',         # 辅助函数内部：带攻击者的技能伤害
    'TRUE_DAMAGE_TYPE'              # 辅助函数内部：真实伤害
)

for ($i = 0; $i -lt $lines.Count; $i++) {
    if ($lines[$i] -notmatch '\.hurt\(') { continue }

    $ok = $false
    foreach ($a in $allowed) { if ($lines[$i] -match [regex]::Escape($a)) { $ok = $true } }

    # 多行写法（如 attacker.hurt(\n ... damageSources().source(...)）向前后各看 3 行
    if (-not $ok) {
        $window = ($lines[[Math]::Max(0, $i - 2)..[Math]::Min($lines.Count - 1, $i + 3)]) -join ' '
        foreach ($a in $allowed) { if ($window -match [regex]::Escape($a)) { $ok = $true } }
    }

    if (-not $ok) {
        $problems += "裸 .hurt( 未走统一流程（第 $($i + 1) 行）：$($lines[$i].Trim())"
    }
}

# ---- 2. 无 credit 的 hurtThroughArmor ----
for ($i = 0; $i -lt $lines.Count; $i++) {
    if ($lines[$i] -match 'hurtThroughArmor\([^,()]+,\s*[^,()]+\);' -and $lines[$i] -notmatch 'hurtThroughArmor\(target, amount\);') {
        $problems += "无 credit 的 hurtThroughArmor（第 $($i + 1) 行）：$($lines[$i].Trim())"
    }
}

# ---- 3. 防递归保护 ----
$postHandlers = 0
$guarded = 0
for ($i = 0; $i -lt $lines.Count; $i++) {
    if ($lines[$i] -match 'LivingDamageEvent\.Post event\) \{') {
        $postHandlers++
        if ($lines[$i + 1] -match 'isSkillDamage\(\)') { $guarded++ }
    }
}

# ---- 4. 物品资源完整性 ----
$tagText = Get-Content -Raw -Encoding UTF8 (Join-Path $res 'data\curios\tags\item\charm.json')
$tabText = Get-Content -Raw -Encoding UTF8 $tab
$zhText = Get-Content -Raw -Encoding UTF8 (Join-Path $res 'assets\chimera\lang\zh_cn.json')
$enText = Get-Content -Raw -Encoding UTF8 (Join-Path $res 'assets\chimera\lang\en_us.json')

$miLines = Get-Content $items
$fieldMap = @{}
for ($i = 0; $i -lt $miLines.Count; $i++) {
    if ($miLines[$i] -match 'ITEMS\.register\("advanced/([a-z0-9_]+)"') {
        $id = $Matches[1]
        for ($k = $i; $k -ge [Math]::Max(0, $i - 3); $k--) {
            if ($miLines[$k] -match 'DeferredItem<Item>\s+([A-Za-z0-9_]+)\s*=') { $fieldMap[$id] = $Matches[1]; break }
        }
    }
}

$missing = @()
foreach ($id in $fieldMap.Keys) {
    $field = $fieldMap[$id]
    if (-not (Test-Path (Join-Path $res "assets\chimera\models\item\advanced\$id.json"))) { $missing += "$id 缺模型" }
    if (-not (Test-Path (Join-Path $res "assets\chimera\textures\item\advanced\$id.png"))) { $missing += "$id 缺贴图" }
    if (-not (Test-Path (Join-Path $res "data\chimera\recipe\$id.json"))) { $missing += "$id 缺配方" }
    if (-not $tagText.Contains("chimera:advanced/$id")) { $missing += "$id 未加入 charm 标签" }
    if (-not $tabText.Contains($field)) { $missing += "$id 未加入创造页" }
    if (-not $zhText.Contains("`"item.chimera.advanced.$id`"")) { $missing += "$id 缺中文名" }
    if (-not $enText.Contains("`"item.chimera.advanced.$id`"")) { $missing += "$id 缺英文名" }
}

Write-Host "===== Chimera 伤害管线 / 资源自检 =====" -ForegroundColor Cyan
Write-Host "伤害路径问题：$($problems.Count)"
Write-Host "攻击触发监听：$postHandlers，已保护：$guarded"
Write-Host "advanced 物品：$($fieldMap.Count)，资源缺失项：$($missing.Count)"

$fail = $false
if ($problems.Count -gt 0) {
    Write-Host "`n[伤害路径] 发现 $($problems.Count) 个问题：" -ForegroundColor Yellow
    $problems | ForEach-Object { Write-Host "  - $_" }
    $fail = $true
}
if ($guarded -lt $postHandlers) {
    Write-Host "`n[防递归] 有 $($postHandlers - $guarded) 个攻击监听缺少 isSkillDamage()" -ForegroundColor Yellow
    $fail = $true
}
if ($missing.Count -gt 0) {
    Write-Host "`n[资源] 发现 $($missing.Count) 个缺失：" -ForegroundColor Yellow
    $missing | ForEach-Object { Write-Host "  - $_" }
    $fail = $true
}

if ($fail) { exit 2 }
Write-Host "`n全部通过 ✔" -ForegroundColor Green
exit 0
