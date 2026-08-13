# 忘情牛肉面 (DelightAdd)

一个为 Minecraft 26.1.2 (Fabric) + Farmer's Delight (农夫乐事) 社区移植版定制的梗向食物模组。

> 忘情牛肉面，吃下之后，忘记所有效果 🤓

## 内容

- **🍜 忘情牛肉面** (`delightadd:obsessed_beef_noodles`)
  - 饥饿值 10 / 饱和度 12.8
  - 吃下后**清除所有状态效果**（忘情）+ 获得**抚慰 III**（4 分钟）
- **💿 忘情牛肉面唱片** (`delightadd:obsessed_beef_noodles_disc`)
  - 稀有度稀有，可放入唱片机播放
  - 所有原版宝箱 10% 概率开出
  - 音乐文件需自行放入资源包：`assets/delightadd/sounds/music/obsessed_beef_noodles.ogg`
    （默认引用原版 otherside 音乐）

## 烹饪锅配方

| 原料 | 数量 |
|---|---|
| farmersdelight:raw_pasta | 1 |
| farmersdelight:beef_patty | 1 |
| farmersdelight:onion | 1 |
| minecraft:carrot | 1 |
| rusticdelight:bell_pepper_slice_green | 1 |

烹饪时间 200 tick（默认），产出忘情牛肉面 ×1。

## 依赖

- Minecraft 26.1.2 (Fabric, 需要 Fabric Loader 0.19+)
- [Farmer's Delight 26.1-3.6.7+refabricated](https://www.curseforge.com/) (农夫乐事：重织)
- Rustic Delight 1.7.0
- Fabric API

## 构建

```bash
# JDK 25 + Fabric Loom 1.17
./gradlew build
```

## 版权说明

- 代码：MIT License
- 物品贴图：AI 生成
- 唱片音乐：默认引用原版 Minecraft 音乐（`minecraft:music_disc.otherside`），
  自定义音乐请自行放入资源包，**请勿在仓库中分发受版权保护的音乐文件**

## Credits

- 创意 & 测试：monkey
- 代码 & 构建：小龙虾 🦞
