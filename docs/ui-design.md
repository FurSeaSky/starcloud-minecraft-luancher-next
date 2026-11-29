# UI 设计规范 / UI Design Specification

本文档记录桌面端界面的**意图与约束**，不记录组件怎么调用。组件用法看代码，代码看不明
白意图时才回到本文。

> **状态 / Status**：桌面端已从 Compose Desktop（`ui` 模块）迁移为 Krema + Vue 3
> （`web/back` + `web/front`），当前仅有技术验证页。本文档描述的设计意图仍然有效，
> 但实现载体已改，文中 `ui` 模块、`StarcloudTheme`、dp 令牌等 Compose 专属表述待随
> 界面产品化重写。
>
> The desktop shell moved from Compose Desktop (`ui`) to Krema + Vue 3
> (`web/back` + `web/front`) and currently ships only a technical verification page.
> The design intent below still holds, but the Compose-specific wording (`ui` module,
> `StarcloudTheme`, dp tokens) needs to be rewritten once the UI is productized.

适用范围：桌面端界面（原 `ui` 模块）。`core` 不涉及界面。

## 1. 界面分区 / Zones

窗口分为四个常驻区域，各自职责互不重叠：

| 区域 | 尺寸 | 底色角色 | 职责 | 禁止 |
| --- | --- | --- | --- | --- |
| 顶栏 TopBar | 高 56dp，通栏 | `surfaceContainer` | 全局身份（产品名 + 当前目的地）、全局操作 | 不放页面级操作 |
| 主导航 NavigationRail | 宽 208dp，左侧通高 | `surfaceContainerLow` | 一级目的地切换 | 不做二级导航、不放设置项 |
| 内容区 Content | 剩余空间 | `surface` | 当前目的地的全部内容 | 不自带顶栏/底栏 |
| 状态栏 StatusBar | 高 28dp，通栏 | `surfaceContainer` | 全局状态（主题、连接状态、后台任务） | 不放操作按钮 |

分区的顺序即视觉层级：底色由外向内逐级变浅（浅色模式）或逐级变亮（深色模式）。
顶栏与状态栏同色，把内容区夹在中间，是刻意的——两端是框架，中间是可变部分。

**内容区自己铺底色**，不由页面负责。页面是无状态片段，不该关心自己坐在什么底色上；
缺这一层，深色模式下页面会透出 `background`，比 `surface` 亮一档，卡片层级随之塌陷。

顶栏与状态栏尺寸集中在 `LauncherShellMetrics`。散落的 `Dp` 字面量正是布局逐渐失序的
起点，所以分区尺寸只允许两处出现：外壳的 metrics 对象，或主题令牌。

## 2. 设计令牌 / Tokens

令牌分五类，都从 `StarcloudTheme` 注入，上层只读语义，不读数值。

| 类别 | 入口 | 说明 |
| --- | --- | --- |
| 颜色 | `MaterialTheme.colorScheme` | 36 个语义角色，全部由主题色阶推导 |
| 排版 | `MaterialTheme.typography` | M3 基线尺寸，字重与字距已调整 |
| 圆角 | `MaterialTheme.shapes` | 五级，比 M3 基线收敛 |
| 间距 | `StarcloudTokens.spacing` | 8 级刻度，主体以 4dp 为基数 |
| 层级 | `StarcloudTokens.elevation` | 4 级，阴影只表达浮起 |

颜色不走自定义入口，直接用 `MaterialTheme.colorScheme`：M3 的语义角色已足够表达启动器
所需的一切，再造一层间接只会让「这个颜色是什么意思」多绕一道。

### 2.1 间距刻度

`hairline 1` / `tight 4` / `compact 8` / `regular 12` / `comfortable 16` /
`spacious 24` / `section 32` / `page 48`（dp）

命名描述用途而非尺寸，避免「用哪一档」退化成猜数：

- 元素内部（标签内边距、图标与文字之间）用 `tight` 或 `compact`
- 同组元素之间用 `compact` 或 `regular`
- 不同组之间用 `comfortable` 或 `spacious`
- 分节之间用 `section`，页面外边距用 `page`

只允许使用刻度内的值。间距一旦随手写数字，视觉节奏就散了。

### 2.2 圆角刻度

`extraSmall 4` / `small 6` / `medium 10` / `large 14` / `extraLarge 20`（dp）

整体比 M3 基线小。桌面启动器是长时间驻留的窗口，圆角越大越显轻浮，也越难与窗口边框
形成秩序。分工：`extraSmall` 给标签，`small` 给按钮与输入框，`medium` 给卡片，
`large` 给面板，`extraLarge` 给对话框等浮层。

### 2.3 层级

`flat 0` / `raised 1` / `floating 3` / `overlay 8`（dp）

层级主要由容器色表达，阴影只用来表达「浮起来」。桌面端可用的分级比触屏少，因为
指针悬停能补充一部分反馈，不需要靠阴影堆叠来提示可交互性。

## 3. 颜色 / Color

### 3.1 色阶是唯一的真源

每套主题定义五组色调（primary / secondary / tertiary / neutral / neutralVariant），
每组 25 档 tone（0–100）。语义角色由 tone 推导，界面代码中**不出现任何字面色值**。

- tone 是 **CIE L\***，不是 OKLab 的 L。二者混用在暗色端会把 surface、容器、描边
  压成同一个近黑色，层级阶梯消失。
- 色域外的 tone **缩 chroma，绝不裁 RGB**。裁 RGB 会移动色相，中间调的品牌色会跑偏。
- 色阶由 `.tools/palette.py` 生成，`.tools/write_palettes.py` 写出 Kotlin 字面量。
  **不要手改 Palette 文件**，改生成器再重跑。

### 3.2 三套主题

| 主题 | 色相倾向 | 用途 |
| --- | --- | --- |
| 海天蓝 SeaSkyBlue（默认） | 245°，清冷的海面与天光 | 通用默认 |
| 星渺灰 StarVastGray | 268°，低彩度的夜与星尘 | 长时间停留、弱干扰 |
| 草原绿 GrasslandGreen | 148°，草地与林荫 | 轻快、生机 |

三套主题共用同一组错误色（28°）。错误色表达语义而非风格，随主题漂移会让「出错了」
这件事的辨识度变得不稳定。

主题是**闭集**：新增一款主题意味着新增一个枚举项与一张色阶表，使用处无需修改——
所有 UI 都只读语义角色，不认识具体主题。

### 3.3 无障碍

正文与关键边界必须满足 WCAG AA（对比度 ≥ 4.5:1）。实测最差项为 4.68（`outline` 对
`surface`，浅色），其余普遍在 6–17 之间达 AAA。

为此浅色方案的 `outline` 取 tone **48** 而不是 M3 基线的 50：50 号只有 4.37，不达标；
48 号是 4.69，三套主题一致。深色方案取 tone 60（5.81–5.88），无需调整。

`outlineVariant`（tone 80／30）对比度约 1.66–2.00，**这是设计本意**：它只做装饰性
分隔线，不承载文字。一旦需要承载文字，改用 `outline`。

### 3.4 用色规则

- 主色（`primary`）只有一个用途：每屏最多一个的主命令。次主动作降级到
  `FilledTonalButton`、`OutlinedButton` 或 `TextButton`，层级按「破坏性递增」排列。
- 层级靠容器色区分：`surface` → `surfaceContainerLow` → `surfaceContainer` →
  `surfaceContainerHigh` → `surfaceContainerHighest`。同一屏内不叠加两种以上卡片层级。
- 标签、角标这类附加信息用 `secondaryContainer`，不抢主按钮的视觉重量。
- 错误只用于「用户必须处理」的失败。普通的空状态、未配置状态用中性色。

## 4. 排版 / Typography

尺寸与行高沿用 M3 基线（15 级），只改字重与字距。

**字距一律归零**。M3 基线的正字距是为拉丁字母设计的，汉字本身已是等宽方块，再加字距
会散架。

字重分配：`display` 用 Light，`headline` 用 Normal，`title` 与 `label` 用 SemiBold，
`body` 用 Normal。SemiBold 而不是 Bold——中文 Bold 在小字号下发糊。

字体为 Sarasa UI SC（更纱黑体），随应用打包，不依赖系统字体。

层级按**用途**而非尺寸选择：

| 层级 | 用途 |
| --- | --- |
| display | 启动器名称等品牌展示，一屏最多一处 |
| headline | 页面标题 |
| title | 卡片标题、分节标题 |
| body | 正文与说明 |
| label | 按钮文字、元信息、标签 |

正文不使用小于 `bodyMedium` 的字号。中文在小字号下的辨识成本高于拉丁字母，
`bodySmall` 只用于支撑性说明，不用于需要连续阅读的段落。

## 5. 组件约束 / Components

规则按「容易用错的地方」记录，不逐条罗列组件。

### 5.1 选择控件

三种切换控件对应三个尺度，不可互换：

- **页签（Tab）** 切内容面板——内容量级相当、用户会在其间反复来回
- **分段按钮（SegmentedButton）** 切同一面板的视图模式——数据不变，呈现方式变
- **菜单（Menu）** 收纳低频命令——不需要常驻可见

单选与多选的分段按钮是不同组件（`SingleChoiceSegmentedButtonRow` /
`MultiChoiceSegmentedButtonRow`），参数名也不同（`selected` / `checked`）。
用错尺度会让层级关系读不出来。

### 5.2 反馈

反馈形式取决于**用户是否必须停下**：

- 能继续干活的用提示条（Snackbar）
- 必须做决定才用对话框（Dialog）
- 用对话框汇报「已完成」是最常见的滥用

提示条的真实落点是外壳底部的宿主，各分区只发出请求，由外壳决定显示在窗口哪一层。
这样提示条不会被困在某个滚动容器里。

耗时超过一秒的操作才值得显示进度。确定进度用 `progress`，不确定用无限循环。

### 5.3 输入

输入框始终带标签。占位符会在输入后消失，标签不会。

错误态用 `isError` + `supportingText` 说明原因，不只在边框变红——颜色不是唯一的
信息通道，色觉障碍用户读不到。

### 5.4 容器

三种卡片按「与背景的关系」选择，而不是按装饰偏好：

- **Card（填充）** 属于页面，是页面内容的自然分割
- **ElevatedCard（浮起）** 属于浮层，从页面之上浮起
- **OutlinedCard（描边）** 需要清晰边界但不该抢注意力的一栏

## 6. 组件样张 / Gallery

`gallery` 包是设计系统的**唯一权威展示面**，也是唯一允许同时展示全部组件的地方。

它有两条硬约束：

1. **每个分区只回答一个问题**，分区之间不互相引用样式。这样任何一处样式回归都只影响
   它自己的分区，而不是一片界面。
2. **样张必须能切换主题与明暗**。切换主题不应改变任何布局，只改变色阶——如果切换后
   布局位移，说明某处把颜色和尺寸耦合了。

非组件样张的页面（如 `home`）不得为了展示而堆砌组件。

## 7. 包结构 / Package Layout

按功能组织，不按层组织。禁止 `intf/`、`impl/`、`dto/` 这类按层划分的包。

```
cn.starcloud.ui
├── Main.kt            窗口与入口
├── LauncherApp.kt     应用根：主题、导航、提示条宿主的装配
├── theme/             设计令牌与主题（色阶、语义映射、排版、间距、圆角、层级）
├── navigation/        一级目的地清单与导航状态
├── shell/             外壳分区（顶栏、主导航、状态栏、骨架）
├── components/        跨页面复用的小组件
├── home/              启动页
├── gallery/           组件样张（含 sections/ 下各分区）
└── preview/           离屏渲染，用于在无显示环境下验证界面
```

`theme/` 与 `shell/` 都不认识具体页面。页面作为参数传入，新增目的地不需要碰这两个包。

## 8. 验证 / Verification

界面必须在**没有显示器的环境**下也能验证。`preview` 包用 `ImageComposeScene` 离屏
渲染出三主题 × 明暗的完整样张：

```bash
cd web/front && npm run typecheck
```

当前载体是 Krema + Vue 3，没有离屏渲染管线：验证靠类型检查加上真实窗口里的人工过目。
后续若恢复自动化样张，再补一条可在无显示环境下运行的路径。

样张按窗口大小切屏，不输出整页长图：一整页塞进屏幕时缩放只有零点一上下，正文会掉到
四五个像素，那时再好的光栅化也是糊的。切屏后每张都是可以 1:1 看的窗口尺寸。

渲染验证通过不等于界面对：它能证明布局没崩、色值没串、组件没漏，不能证明交互手感。
涉及交互的改动仍需人工过一遍。

## 9. 渲染倍率 / Display Scale

汉字在桌面上发灰，多数情况不是字体渲染参数的问题，而是窗口的渲染倍率与屏幕的实际
缩放对不上。Compose 的 `Density` 完全取自 AWT 的 `GraphicsConfiguration` 变换，
而 X11 只接受**整数**倍率——倍率停在 1 时，1x 画好的窗口被合成器放大，重采样把
笔画摊进相邻像素，边缘因此泛灰、笔画因此发虚。

因此启动时把倍率交给 JDK，取值来源按优先级：系统属性 `-Dstarcloud.ui.scale=2`、
环境变量 `STARCLOUD_UI_SCALE`、桌面环境已经设好的 `GDK_SCALE`。GTK 在小数缩放下会
把整数部分留给 `GDK_SCALE`、小数写进 `GDK_DPI_SCALE`，所以前者为 1 或未设时才回落到
后者，不能把两者相乘。三个来源都没有则完全不干预，用平台默认。取值小于 1 会被拒绝
而不是静默照用。小数会向上取整，因为 JDK 对小数是直接截断的，向下取整等于主动降低
清晰度。生效的来源会写进启动日志，避免出现「设了却没生效、又看不出是谁生效」的情况。

代价是倍率抬高后逻辑屏幕变小，窗口默认尺寸可能放不下，所以要按可用屏幕收一收。

字号越小越吃亏：`bodySmall`、`labelSmall` 这类元信息文字在 1x 下实心笔画占比只有
百分之十八上下，2x 能到百分之四十。真要看清这些小字，倍率比任何字体参数都有效。

## 10. 已知取舍 / Trade-offs

- **不做自定义颜色入口**。M3 语义角色够用，再造一层间接只会增加理解成本。
- **阴影分级只有四级**。桌面端层级主要靠容器色，堆叠阴影会让深色模式显得脏。
- **主题闭集**。看似不如开放配置灵活，但保证了每套主题都经过对比度校验。
  允许用户随意调色，等于把无障碍责任推给用户。
- **样张只有一套**，没有按明暗分别维护两份。样张与真实界面共用组件，分开维护必然漂移。
- **倍率不问合成器**。读 EDID 或问 Wayland 合成器都要额外依赖，猜错时界面会小到不可
  用。只读桌面环境已经写好的 `GDK_SCALE` / `GDK_DPI_SCALE`，其余情况要求显式给值。
