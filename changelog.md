# 1.3.1

## English

- Removed unused configuration code.
- Added support for Minecraft 26.3.

## 中文

- 删除无用配置项及相关代码。
- 支持 Minecraft 26.3。

# 1.3

## English

- Replaced the `hurtAndBreak` Redirect with an `isDamageableItem` injection that treats Unbreakable-enchanted items as non-damageable.
- Added a `setDamageValue` Mixin injection to prevent direct durability loss on Unbreakable-enchanted items, including items used in crafting.
- Added support for Minecraft 26.x.

## 中文

- 将 `hurtAndBreak` Redirect 替换为 `isDamageableItem` 注入，使带不毁附魔的物品被判定为不可损坏。
- 新增 `setDamageValue` Mixin 注入点，阻止带不毁附魔的物品被直接扣除耐久，包括用于合成的物品。
- 增加对26.x版本支持。

# 1.2

## English

- Expanded Unbreakable's supported items from `minecraft:enchantable/durability` to `c:enchantables` for broader mod compatibility.

## 中文

- 不毁附魔的适用物品标签由 `minecraft:enchantable/durability` 改为 `c:enchantables`，支持更多模组物品。

# 1.1

## English

- Made Unbreakable available through enchanting tables, librarian trades, and random enchanted loot.
- Added Unbreakable to the double trade price enchantment tag.
- Added English and Simplified Chinese enchantment descriptions.

## 中文

- 不毁附魔现可通过附魔台、图书管理员交易及随机附魔战利品获取。
- 将不毁附魔加入双倍交易价格标签。
- 补充英文与简体中文附魔描述。

# 1.0

## English

- Initial release for Minecraft 1.21.1 on NeoForge.
- Added the Unbreakable enchantment to prevent durability loss through `hurtAndBreak`, with English and Simplified Chinese names.

## 中文

- 发布适用于 Minecraft 1.21.1 / NeoForge 的初始版本。
- 新增不毁附魔，阻止通过 `hurtAndBreak` 扣除耐久，并提供英文与简体中文名称。
