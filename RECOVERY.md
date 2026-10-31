# RECOVERY —— plaincraft-refined-buckets-frog-model-fix（Refined Buckets 青蛙桶模型修复） 源码恢复记录

本工程由**客户端已部署 jar 反编译**恢复而来。原始源码已彻底丢失（工作区内不存在同名工程），
本目录是唯一可编译的源码形态。

## 1. 来源

| 项 | 值 |
| --- | --- |
| 部署 jar | `[资源包修复]plaincraft-refined-buckets-frog-model-fix-0.1.0-local.jar` |
| 完整路径 | `D:\minecraft\Plain Craft Launcher 2\.minecraft\versions\【云游四海】WAYFARING\mods\[资源包修复]plaincraft-refined-buckets-frog-model-fix-0.1.0-local.jar` |
| 字节数 | 8922 |
| SHA-256 | `cae50e0775e6d362bec85e87a9a44e370f8e450cec54472f60f29df0d2ca354e` |
| mod id | 见 `src/main/resources/fabric.mod.json` |

> 硬约束：恢复过程**只读**客户端 mods 目录，未修改、未替换、未部署任何 jar。

## 2. 映射与工具链（为什么源码里是 class_XXXX）

部署 jar 是 **intermediary 命名**（`net/minecraft/class_525`、`method_XXXX`），
所以流水线刻意**不做 remap**：

- 反编译：`vineflower-1.10.1.jar`，`-e=<实例>/client-intermediary.jar` 作为库 classpath；
- 源码因此保留 `class_XXXX` / `method_XXXX` 中间名；
- 编译：`mappings "net.fabricmc:intermediary:1.21.1:v2"` —— 中间名在 intermediary 映射下就是合法标识符，
  **源码一处都不用改**。若改用 officialMojangMappings，反编译产物里上千处中间名要全部改写。

工具链版本（全部取自本机 gradle 缓存，离线）：

| 组件 | 版本 |
| --- | --- |
| fabric-loom | 1.16.3 |
| gradle wrapper | 9.4.1 |
| mappings | `net.fabricmc:intermediary:1.21.1:v2` |
| 反编译器 | vineflower 1.10.1 |
| JDK | 21 |

## 3. 验收

构建命令（离线、干净构建）：

```powershell
$env:JAVA_HOME='C:\Program Files\Java\jdk-21'
.\gradlew.bat clean build -x test --offline --console=plain
```

| 项 | 部署件 | 本工程产物 |
| --- | --- | --- |
| 文件 | [资源包修复]plaincraft-refined-buckets-frog-model-fix-0.1.0-local.jar | plaincraft-refined-buckets-frog-model-fix-0.1.0-local.jar |
| 字节数 | 8922 | 9301 |
| class 数 | 1 | 1 |
| SHA-256 | `cae50e0775e6d362bec85e87a9a44e370f8e450cec54472f60f29df0d2ca354e` | `a6c88a8ff9408c82945e168bfd5c5b8e0d5409ed02dfab9ab60c4297c8236528` |

class 数 1:1 一致、非 class 资源件与部署件逐字节相同；唯一差异是
`META-INF/MANIFEST.MF`（loom 生成的 415 B vs 部署件 66 B）与重新编译后的 class 调试信息。
部署件 manifest 只有 `Manifest-Version: 1.0` + `Created-By: 25.0.3`，说明原始构建是
javac+jar 手工打的包，不是 loom 产物；本工程用标准 loom 流程构建，manifest 多出
`Fabric-Loom-*` / `Fabric-Mapping-Namespace: intermediary` 等属性，属预期差异。
1 个类 `PlainCraftRefinedBucketsFrogModelFix`（`ModInitializer`，用 Fabric API 的
`ResourceManagerHelper.registerBuiltinResourcePack` 注册内置资源包 `resourcepacks/fixes`，
`ResourcePackActivationType.ALWAYS_ENABLED`）。资源包 4 个文件（3 个 frog 桶模型 + pack.mcmeta）
与部署件逐字节相同。

编译依赖：`modCompileOnly "net.fabricmc.fabric-api:fabric-api:0.116.14+1.21.1"`（本机缓存版本）。
只 compileOnly，不打进产物（运行时由客户端已装的 Fabric API 提供）。
反编译产物一次编译通过，没有手工改写。

## 4. 复现步骤

1. 从客户端 mods 目录**只读**取出部署 jar（路径见上表）。
2. 解包，`*.class` 与 `META-INF/` 之外的全部资源按字节原样拷进 `src/main/resources`。
3. 用 vineflower 反编译 class（库 classpath 用实例的 `client-intermediary.jar`）到 `src/main/java`。
4. 按本文件的 `build.gradle`（loom 1.16.3 + intermediary 映射）离线构建。
5. 与部署件做 class 数 / 字节数 / 关键资源 SHA-256 对账。

## 5. 踩过的坑

通用坑（11 个恢复工程共用）：

- **用 officialMojangMappings 会需要改上千处中间名**：反编译产物里是 `class_XXXX`，
  只有 intermediary 映射能直接编译。
- **loom 版本**：`1.7-SNAPSHOT` 在配置阶段报
  `Could not create an instance of type LoomGradleExtensionImpl`，必须 `1.16.3`。
- **wrapper 版本**：gradle `9.4.1` 本地缓存有发行版，配 loom 1.16.3 可通过配置阶段。
- **jar 路径含 `[ ]`**：PowerShell 的 `Test-Path` / `Get-Item` 会当成通配符，
  必须用 `-LiteralPath`，否则报 `jar not found` 截断路径。
- **资源不要做 expand**：`processResources` 里对 `fabric.mod.json` 做 `expand`
  会改写字节；这些 mod 的 json 里没有占位符，原样拷贝才能与部署件 SHA 对齐。
- 反编译输出的“多余强转”（`(Object)` / `(class_XXX)`）要**按方法名精确剥**，
  不能全局删——日志调用的 varargs 强转是必需的。