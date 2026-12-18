<div align="center">

# PlainCraft Refined Buckets Frog Model Fix

**Refined Buckets 青蛙桶 3D 物品模型常驻资源包修复（Minecraft 1.21.1 · Fabric）**

![Minecraft 1.21.1](https://img.shields.io/badge/Minecraft-1.21.1-62B47A?style=flat-square)
![Fabric Loader](https://img.shields.io/badge/Loader-Fabric-DBD0B4?style=flat-square)
![Environment Client](https://img.shields.io/badge/Environment-Client-5B9BD5?style=flat-square)
![Java 21+](https://img.shields.io/badge/Java-21%2B-ED8B00?style=flat-square)
![License MIT](https://img.shields.io/badge/License-MIT-blue?style=flat-square)
[![GitHub Stars](https://img.shields.io/github/stars/My-World-Traveling-the-World/PlainCraft-Refined-Buckets-Frog-Model-Fix?style=flat-square)](https://github.com/My-World-Traveling-the-World/PlainCraft-Refined-Buckets-Frog-Model-Fix/stargazers)
[![GitHub Issues](https://img.shields.io/github/issues/My-World-Traveling-the-World/PlainCraft-Refined-Buckets-Frog-Model-Fix?style=flat-square)](https://github.com/My-World-Traveling-the-World/PlainCraft-Refined-Buckets-Frog-Model-Fix/issues)

</div>

## 解决的问题

修复 Minecraft 1.21.1 下 **Refined Buckets / 青蛙桶（`bucket_of_frog` 命名空间）** 三种气候变种物品的模型显示异常，通过高优先级常驻内置资源包提供修正后的 3D 物品模型定义，无需玩家手动在资源包菜单中启用或调整顺序。

## 目标模组与运行端

| 项 | 值 |
| --- | --- |
| 模组 ID | `plaincraft_refined_buckets_frog_model_fix` |
| 当前版本 | `0.1.0-local` |
| 目标范围 | `bucket_of_frog` 命名空间青蛙桶物品模型（Refined Buckets 相关模型资源） |
| 运行端（`environment`） | `client`（仅客户端） |
| 许可证 | `MIT`（见 `fabric.mod.json`） |

## 实现机制

通过 Fabric API 内置资源包注册机制与模型资源覆写实现：

1. **常驻内置资源包注册**：主入口 `PlainCraftRefinedBucketsFrogModelFix`（`ModInitializer`）调用 `ResourceManagerHelper.registerBuiltinResourcePack`，以 `ResourcePackActivationType.ALWAYS_ENABLED` 注册 `plaincraft_refined_buckets_frog_model_fix:fixes`（对应目录 `src/main/resources/resourcepacks/fixes`）。
2. **模型覆写内容**（`pack_format: 34`，适配 Minecraft 1.21.1）：
   - `assets/bucket_of_frog/models/item/cold.json`
   - `assets/bucket_of_frog/models/item/temperate.json`
   - `assets/bucket_of_frog/models/item/warm.json`

> [!NOTE]
> 本工程由已部署 JAR 反编译恢复而来，采用 `net.fabricmc:intermediary:1.21.1:v2` 映射与 `-proc:none` 编译，详情见 [RECOVERY.md](RECOVERY.md)。

## 依赖关系

- `fabricloader`: `>=0.16.0`
- `minecraft`: `1.21.1`
- `java`: `>=21`
- `fabric-api`: `*`（编译期 `modCompileOnly "net.fabricmc.fabric-api:fabric-api:0.116.14+1.21.1"`，运行时由客户端 Fabric API 提供）

## 构建方式

环境要求：JDK 21，Gradle Wrapper（9.4.1）。

```powershell
.\gradlew.bat clean build -x test --offline --console=plain
```

如需联网解析缓存依赖，可移除 `--offline`。构建产物输出至 `build/libs/`。

## 整合包当前状态

- 作为整合包客户端常驻模型修复补丁启用，强制开启内置资源包覆写三种青蛙桶物品模型。
---

## 🧩 云游四海生态

本项目属于 **[云游四海（PlainCraft）](https://github.com/My-World-Traveling-the-World)** Minecraft 1.21.1 Fabric 开源模组生态：

- 🌏 **[云游四海组织主页](https://github.com/My-World-Traveling-the-World)** — 全生态 44 个公开模组/组件索引与世界生成架构总览
- 🔌 **[PlainCraft-Worldgen-API](https://github.com/My-World-Traveling-the-World/PlainCraft-Worldgen-API)** — 公共世界生成与负载协同前置契约（`roadweaver_api`）
- 🌊 **[Streams-Reflowing](https://github.com/My-World-Traveling-the-World/Streams-Reflowing)** → 🏯 **[PlainCraft-Great-Wall](https://github.com/My-World-Traveling-the-World/PlainCraft-Great-Wall)** → 🛤️ **[Roadweaver-Remastered](https://github.com/My-World-Traveling-the-World/Roadweaver-Remastered)** — 主世界严格串行生成核心三部曲
