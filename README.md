# Starcloud Launcher — Java 重构线[已归档]
跨平台 Minecraft 启动器，采用清晰的分层架构重新实现。本仓库是 Java 重构线，与现有 .NET + WinUI 3 实现并行开发。

A cross-platform Minecraft launcher, rebuilt with a clean architecture. This repository is the Java refactor line, developed in parallel with the existing .NET + WinUI 3 implementation.

---

## 目录

- [项目定位](#项目定位)
- [架构](#架构)
- [技术栈](#技术栈)
- [快速开始](#快速开始)
- [开发规范](#开发规范)
- [状态](#状态)
- [许可证](#许可证)

---

## 项目定位

本仓库是 Starcloud Minecraft Launcher 的 Java 重构线，与现有 .NET + WinUI 3 实现并行开发。

### 重构目标

- 将平台无关的核心逻辑（认证、下载、校验、版本管理、启动参数构建）收敛到单一 `core` 模块，消除现有实现中平台层与核心层的隐性耦合。
- 桌面端使用 Vue 3 + Krema 统一 Windows / Linux 的 UI 与品牌视觉：WebView 渲染界面，Java 承载业务逻辑并通过 IPC 暴露命令。
- 安卓端使用 Kotlin 原生 UI，共享同一 `core`。
- 保留产品原有能力：微软设备码登录、离线登录、第三方登录（authlib-injector / Yggdrasil）、下载与校验、版本管理、启动。
- 在认证链路上改进旧实现的"令牌不落盘、每次重登"策略，改为"令牌持久化 + 静默刷新"，减少用户重复登录。

现有 .NET + WinUI 3 仓库继续维护，本仓库作为重构线独立推进。

现有仓库中的历史实现（Rust + Tauri、Uno 跨平台路线等）不进入本仓库。本仓库从零建立干净结构，不复制任何旧目录结构。

---

## Project Scope

This repository is the Java refactor line of Starcloud Minecraft Launcher, developed in parallel with the existing .NET + WinUI 3 implementation.

### Refactor Goals

- Consolidate platform-independent core logic (auth, download, verification, version management, launch argument building) into a single `core` module, removing implicit coupling between platform and core layers in the existing implementation.
- Unify Windows / Linux UI and brand visual with Vue 3 + Krema: a WebView renders the interface, Java carries the business logic and exposes it to the frontend over IPC.
- Use Kotlin native UI on Android, sharing the same `core`.
- Preserve existing product capabilities: Microsoft device code login, offline login, third-party login (authlib-injector / Yggdrasil), download and verification, version management, launch.
- Improve the authentication strategy from "tokens in memory only, re-login every session" to "persisted tokens + silent refresh", reducing repeated logins for users.

The existing .NET + WinUI 3 repository continues to be maintained. This repository advances independently as the refactor line.

Historical implementations in the existing repository (Rust + Tauri, Uno cross-platform route, etc.) do not enter this repository. This repository is built from a clean structure and does not copy any legacy directory layout.

---

## 架构

```text
android ──► core ◄── web/back
```

| 模块 | 职责 |
| --- | --- |
| `core` | 平台无关的核心逻辑：认证、下载、校验、版本管理、启动参数构建 |
| `web/back` | 桌面端壳层：Krema 窗口、IPC 命令，把 `core` 的能力暴露给前端 |
| `web/front` | 桌面端界面：Vue 3 + Vite，通过 `window.krema.invoke` 调用后端命令 |
| `android` | 安卓端 UI 与平台集成，基于 Kotlin（尚未纳入构建） |

### 依赖规则

- `core` 零平台依赖，不得引用 `javafx.*`、`android.*`、`java.awt.*` 或任何操作系统特定 API。
- `web/back` 与 `android` 只依赖 `core`，互不依赖。
- 没有任何模块依赖 `web/back` 或 `android`。
- 规则由 CI 检查，违反即阻断合并。

---

## Architecture

```text
android ──► core ◄── web/back
```

| Module | Responsibility |
| --- | --- |
| `core` | Platform-independent core logic: auth, download, verification, version management, launch argument building |
| `web/back` | Desktop shell: Krema window and IPC commands exposing `core` to the frontend |
| `web/front` | Desktop UI: Vue 3 + Vite, calling backend commands through `window.krema.invoke` |
| `android` | Android UI and platform integration, built on Kotlin (not yet in the build) |

### Dependency Rules

- `core` has zero platform dependencies. It must not reference `javafx.*`, `android.*`, `java.awt.*`, or any OS-specific API.
- `web/back` and `android` depend only on `core` and not on each other.
- Nothing depends on `web/back` or `android`.
- These rules are enforced in CI. Violations block merging.

---

## 技术栈

| 层 | 技术 |
| --- | --- |
| 构建 | Maven（根聚合 pom：`core` 与 `web` 两个模块） |
| 语言 | Java 25（`core`、`web/back`）/ TypeScript（`web/front`） |
| 桌面壳 | Krema（系统 WebView + Java，不打包 Chromium） |
| 桌面 UI | Vue 3 + Vite |
| 安卓 UI | Kotlin + Android SDK（规划中） |
| JSON | Gson（`core`）/ Jackson（Krema IPC） |
| 测试 | JUnit 5（`core`） |
| 格式 | Spotless + google-java-format |
| 打包 | `krema build` 产出可 `java -jar` 独立运行的单文件 jar |

### 版本要求

- JDK 25（全项目；Krema 的 FFM 依赖与 CLI 都只接受 25）。
- Maven 3.9 及以上（Krema 直接调用 PATH 上的 `mvn`）。
- Node.js 与 npm（`web/front`）。

---

## Tech Stack

| Layer | Technology |
| --- | --- |
| Build | Maven (root aggregator pom with `core` and `web` modules) |
| Language | Java 25 (`core`, `web/back`) / TypeScript (`web/front`) |
| Desktop shell | Krema (system WebView + Java, no bundled Chromium) |
| Desktop UI | Vue 3 + Vite |
| Android UI | Kotlin + Android SDK (planned) |
| JSON | Gson (`core`) / Jackson (Krema IPC) |
| Testing | JUnit 5 (`core`) |
| Formatting | Spotless + google-java-format |
| Packaging | `krema build` produces a single-file jar runnable with `java -jar` |

### Version Requirements

- JDK 25 (whole project; both Krema's FFM binding and its CLI accept 25 only).
- Maven 3.9 or newer (Krema invokes `mvn` from `PATH`).
- Node.js and npm (`web/front`).

---

## 快速开始

### 构建

```bash
mvn package
```

### 运行桌面端（开发模式）

需要 JDK 25、Maven 与 Krema CLI：

```bash
npm install -g @krema-build/krema
cd web && npm install && cd front && npm install
cd .. && krema dev
```

`krema dev` 会启动 Vite 开发服务器、编译 `back/src-java` 并打开原生窗口。

### 运行测试

```bash
mvn test
```

`mvn test` 只跑单元测试（`*Test.java`，不访问网络，使用 mock / 本机桩）。
真实访问网络的用例放在集成测试（`*IT.java`），由 failsafe 在 `mvn verify` 阶段默认执行，
其中访问 BMCLAPI 的用例都标记了 `@Tag("network")`，但 failsafe 不按该标签过滤，默认照常运行。
单独跑集成测试：`mvn -pl core test-compile failsafe:integration-test failsafe:verify`，或指定类
`mvn -pl core test-compile failsafe:integration-test failsafe:verify -Dit.test=VersionIT`。

标记为 `hitl` 的集成测试要连真实认证服务器并人工操作，默认被 failsafe 排除。
它们同时受 `-Dgroups` 与 `-DexcludedGroups` 约束，所以启用时要把排除项也置空：

```bash
mvn -pl core verify -Dhitl.excluded= -Dgroups=hitl -Dit.test=MicrosoftAuthIT
```

| 测试类 | 覆盖内容 | 需要的输入 |
| --- | --- | --- |
| `MicrosoftAuthIT#hitlRealLogin` | 真实设备码登录 | `-Dhitl.clientId=<id>`，`-Dhitl.legacy=false` 走新版端点 |
| `MicrosoftAuthIT#hitlRefreshAndLogout` | 登录 → 刷新 → 注销 | 同上 |
| `YggdrasilAuthIT#hitlRealLogin` | 登录 → 刷新 → 注销 | `-Dhitl.yggdrasilServer=<url> -Dhitl.username=<name> -Dhitl.password=<pwd>` |

属性缺省时会提示在终端输入，因此不要重定向标准输入。每个 HITL 测试都有 `main` 方法，
可以直接在 IDE 里运行，无需 Maven。

### 构建桌面端

```bash
cd web && krema build
```

产物 `web/target/starcloud-web-standalone.jar` 为自包含单文件 jar：

```bash
java --enable-native-access=ALL-UNNAMED -jar web/target/starcloud-web-standalone.jar
```

> Krema 使用系统 WebView（Windows WebView2 / macOS WebKit / Linux WebKitGTK），
> 不打包 Chromium。应用只能在目标平台上构建运行，不支持交叉打包。

---

## Quick Start

### Build

```bash
mvn package
```

### Run Desktop (Development)

Requires JDK 25, Maven, and the Krema CLI:

```bash
npm install -g @krema-build/krema
cd web && npm install && cd front && npm install
cd .. && krema dev
```

`krema dev` starts the Vite dev server, compiles `back/src-java`, and opens a native window.

### Run Tests

```bash
mvn test
```

`mvn test` runs unit tests only (`*Test.java`, no network access: mocks / local stubs).
Tests that reach the network live in integration tests (`*IT.java`) and run by default in
`mvn verify` through failsafe. The cases that hit BMCLAPI are tagged `@Tag("network")`, but
failsafe does not filter on that tag, so they still run by default. To run integration tests
alone, use `mvn -pl core test-compile failsafe:integration-test failsafe:verify` or pick a class with
`mvn -pl core test-compile failsafe:integration-test failsafe:verify -Dit.test=VersionIT`.

Integration tests tagged `hitl` talk to real authentication servers and need a human in the
loop, so failsafe excludes them by default. They are governed by both `-Dgroups` and
`-DexcludedGroups`, so enabling them means clearing the exclusion too:

```bash
mvn -pl core verify -Dhitl.excluded= -Dgroups=hitl -Dit.test=MicrosoftAuthIT
```

| Test | Covers | Input |
| --- | --- | --- |
| `MicrosoftAuthIT#hitlRealLogin` | real device-code login | `-Dhitl.clientId=<id>`, `-Dhitl.legacy=false` for the modern endpoints |
| `MicrosoftAuthIT#hitlRefreshAndLogout` | login → refresh → logout | same as above |
| `YggdrasilAuthIT#hitlRealLogin` | login → refresh → logout | `-Dhitl.yggdrasilServer=<url> -Dhitl.username=<name> -Dhitl.password=<pwd>` |

Missing properties are prompted for on the terminal, so do not redirect stdin. Every
HITL test also has a `main` method, so it can be run from the IDE without Maven.

### Build Desktop

```bash
cd web && krema build
```

The artifact `web/target/starcloud-web-standalone.jar` is a self-contained single-file jar:

```bash
java --enable-native-access=ALL-UNNAMED -jar web/target/starcloud-web-standalone.jar
```

> Krema uses the system WebView (Windows WebView2 / macOS WebKit / Linux WebKitGTK) and
> does not bundle Chromium. Artifacts can only be built and run on the target platform.

---

## 开发规范

提交信息格式、PR 规范、架构规则、测试规则、评审规则、AI 生成代码限制，均见 `CONTRIBUTING.md`。
桌面端界面的分区、设计令牌、配色与组件约束见 `docs/ui-design.md`（界面的产品化实现尚未开始）。

---

## Contributing

Commit message format, PR rules, architecture rules, testing rules, review rules, and AI-generated code restrictions are documented in `CONTRIBUTING.md`.
Desktop shell zones, design tokens, color and component constraints are documented in `docs/ui-design.md` (the productized UI has not been implemented yet).

---

## 状态

- [x] Maven 多模块骨架
- [x] `core` 零平台依赖约束
- [x] Krema 桌面壳可运行（`krema dev` 窗口 + `krema build` 单文件 jar）
- [x] 端到端 IPC（同步命令 `app.version`、异步命令 `versions.list`）
- [ ] 桌面界面（当前仅为技术验证页，未实现产品界面）
- [ ] 认证链路（离线 UUID、Microsoft 登录、第三方登录）
- [ ] 下载与校验
- [ ] 版本管理与启动
- [ ] 安卓端
- [ ] CI（构建、测试、依赖规则检查、跨平台打包）

---

## Status

- [x] Maven multi-module skeleton
- [x] `core` zero platform dependency constraint
- [x] Runnable Krema desktop shell (`krema dev` window + `krema build` single-file jar)
- [x] End-to-end IPC (sync command `app.version`, async command `versions.list`)
- [ ] Desktop UI (currently a technical verification page, no product UI yet)
- [ ] Auth pipeline (offline UUID, Microsoft login, third-party login)
- [ ] Download and verification
- [ ] Version management and launch
- [ ] Android module
- [ ] CI (build, test, dependency rule check, cross-platform packaging)

---

## 许可证

本项目采用 MIT 许可证，并附带署名条款。完整条款见 `LICENSE`。

---

## License

This project is licensed under MIT, with an attribution clause. See `LICENSE` for the full terms.