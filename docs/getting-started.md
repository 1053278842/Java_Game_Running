# 快速开始

## 环境要求

| 用途 | 要求 |
| --- | --- |
| 源码运行 | JDK 8 或更高 |
| 打包 exe | JDK 17 或更高（`jpackage`） |
| 打包 exe（Windows） | WiX Toolset 3.14（脚本会自动下载） |

没有第三方依赖，不需要 Maven / Gradle。

## 获取代码

```powershell
git clone https://github.com/1053278842/Java_Game_Running.git
cd Java_Game_Running
```

## 源码运行（Windows）

```powershell
powershell -ExecutionPolicy Bypass -File scripts/build.ps1
powershell -ExecutionPolicy Bypass -File scripts/run.ps1
```

## 源码运行（Linux / macOS）

```bash
bash scripts/build.sh
bash scripts/run.sh
```

## 手动编译

```powershell
New-Item -ItemType Directory -Force build\classes | Out-Null
javac -encoding UTF-8 -d build\classes (Get-ChildItem src -Recurse -Filter *.java).FullName
Copy-Item src\Img build\classes\Img -Recurse
java -cp build\classes Game.GameFrame
```

图片必须放在 classpath 根目录的 `Img/` 下，代码里用 `/Img/xxx.png` 读取；漏拷会直接 NPE。

## 打包成 exe

```powershell
# 安装包（每用户安装）
powershell -ExecutionPolicy Bypass -File scripts/package-exe.ps1

# 免安装目录 + zip
powershell -ExecutionPolicy Bypass -File scripts/package-exe.ps1 -Portable
```

产物在 `dist/`：`GameRunning-1.0.0.exe` 或 `GameRunning-1.0.0-portable.zip`。

## 目录结构

```
Java_Game_Running/
├── src/Game/
│   ├── GameFrame.java       # 窗口入口
│   ├── GamePanel.java       # 游戏循环、输入、绘制
│   ├── AutoFindWay.java     # 敌人寻路
│   ├── Gird.java            # 可行走网格
│   ├── Player.java          # 玩家速度/惯性
│   ├── Empty.java           # 敌人
│   ├── Building.java        # 房子/梯子/门/围栏
│   ├── InteractiveBox.java  # 可交互箱子/涂鸦墙
│   ├── CollisionBox.java    # 碰撞箱
│   └── ...
├── src/Img/                 # 场景素材
├── scripts/
├── images/
├── docs/
└── README.md
```

## 用 Eclipse 打开

`File → Import → Existing Projects into Workspace`，选仓库根目录，运行 `src/Game/GameFrame.java`。Eclipse 会把 `src/Img` 复制到 `bin/Img`，所以图片能正常加载。