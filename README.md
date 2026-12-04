# Java_Game_Running

**躲开会 A\* 追你的敌人，凑齐 3 罐颜料完成涂鸦。**

2018 年学 Java 时写的横版跑酷 demo：角色在两层楼的小场景里跑动、爬梯子、进门传送，一边躲开会自动寻路的「敌人」，一边翻箱倒柜找颜料。2026 年补了构建脚本、窗口尺寸修正和 exe 打包。

![Java](https://img.shields.io/badge/Java-8%2B-orange)
![Swing](https://img.shields.io/badge/UI-Swing-blue)
![Dependencies](https://img.shields.io/badge/dependencies-0-brightgreen)
![Package](https://img.shields.io/badge/package-exe-success)

![主界面](images/hero.png)

![跑动与被抓](images/demo.gif)

## 这是什么

- 一个 300 × 300 的横版小场景：两层楼、梯子、传送门、箱子、涂鸦墙。
- 方向键控制角色跑动，镜头跟随；敌人「Empty」每帧用 A\* 算一条到你的最短路线，慢慢逼近。
- 收集 3 罐颜料后，到涂鸦墙前读条完成涂鸦即胜利；被敌人碰到则 GAME OVER。

## 能干什么

- **想复习 A\* 在游戏里的用法**：`Game.AutoFindWay` 把地图铺成 1px 步长的网格，实时算敌人到玩家的下一步。
- **想看一个完整的游戏循环**：输入、速度与惯性、镜头滚动、碰撞、读条、胜利/失败判定都在 `GamePanel` 里。
- **想加关卡**：场景元素（房子、梯子、门、箱子）都是 `Building` / `InteractiveBox` 对象，改坐标就能摆位置。
- **不想装 Eclipse**：JDK 8+ 加一条 `scripts/run.ps1` 就能跑。
- **只想玩**：Release 里的 exe 双击安装，自带 JRE。

## Quick Start

```powershell
git clone https://github.com/1053278842/Java_Game_Running.git
cd Java_Game_Running
powershell -ExecutionPolicy Bypass -File scripts/run.ps1
```

需要 JDK 8+（打包 exe 需要 JDK 17+）。或者直接下载 [Release](https://github.com/1053278842/Java_Game_Running/releases) 里的 `GameRunning-1.0.0.exe`。

## 怎么玩

| 按键 | 动作 |
| --- | --- |
| ← / → | 左右跑，长按有助跑加速 |
| ↑ / ↓ | 在梯子范围内上下爬 |
| ↑ | 站在传送门前，自动传送到同编号的另一扇门 |
| 空格 | 对着箱子/涂鸦墙读条交互 |

目标：翻箱子找到 3 罐颜料 → 涂鸦墙上出现跳动箭头 → 靠近按空格读条 → 显示 `Win !`。

## 怎么实现的

```mermaid
flowchart LR
    A["键盘输入"] --> B["速度 / 惯性<br/> collide 碰撞"]
    B --> C["镜头滚动<br/>背景与物件平移"]
    C --> D["敌人取 A* 路径<br/>下一步"]
    D --> E{"碰到玩家?"}
    E -- 是 --> F["GAME OVER"]
    E -- 否 --> A
```

- 游戏循环是一个 20ms 的线程（`GamePanel.startGame()`），每帧依次处理敌人移动、碰撞、玩家缓冲、读条和重绘，约 50 FPS。
- 地图网格 `Gird` 用 1px 间距铺出两层地面，并在梯子位置补一条竖线，`AutoFindWay` 就在这张图上做 BFS/A\* 式扩散。
- 镜头：角色走到画面 1/3 处之前人动背景不动，之后背景反向平移，形成跟随效果。

## 打包成 exe

| 方式 | 命令 | 产物 |
| --- | --- | --- |
| 源码运行 | `scripts\run.ps1` | 直接开窗口 |
| 免安装 | `scripts\package-exe.ps1 -Portable` | `dist\GameRunning-1.0.0-portable.zip` |
| 安装包 | `scripts\package-exe.ps1` | `dist\GameRunning-1.0.0.exe`（自带 JRE） |

## 文档

| 文档 | 内容 |
| --- | --- |
| [docs/getting-started.md](docs/getting-started.md) | 环境、编译、运行、打包、目录结构 |
| [docs/architecture.md](docs/architecture.md) | 游戏循环、A\* 网格、镜头与碰撞 |
| [docs/usage.md](docs/usage.md) | 操作、道具、胜负条件 |
| [docs/troubleshooting.md](docs/troubleshooting.md) | 常见报错与排查 |
| [docs/changes.md](docs/changes.md) | 2026 年相对 2018 原版的改动 |

## 说明

- 原项目写于 2018 年，Eclipse 工程；2026 年修了窗口裁切、图片路径大小写、空转线程等问题，详见 [docs/changes.md](docs/changes.md)。
- 原版角色是一个黑色矩形占位，现在用 `Graphics` 画了一个简单小人，敌人仍是 `Img/Empty.png` 素材。
- 敌人每帧重算整张网格的最短路，地图再大就会卡；当前 640 × 300 的规模下够用。

<details>
<summary>English</summary>

A small side-scrolling Java/Swing game: run and climb through a two-floor scene, dodge an enemy that chases you with grid-based A\* pathfinding, and collect three paint cans to finish the graffiti. Includes a 50 FPS game loop, camera scrolling, ladders, teleport doors, and an interaction progress bar.

</details>