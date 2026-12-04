# 相对原版的改动

原项目是 2018 年的 Eclipse 工程，只提交了 `src`、`bin` 和 Eclipse 配置。2026 年为了能直接跑、能打包、能对外介绍做了以下改动，玩法和关卡没有重做。

## 修复

| 问题 | 现象 | 处理 |
| --- | --- | --- |
| 窗口按外框设大小 | `setSize(fw + 11, fh)` 让客户区只有约 287 × 276，背景图底部被裁 | 改用 `pack()` + `setContentPane`，客户区按背景高度 300 × 300 |
| 敌人图片路径大小写不一致 | `/img/Empty.png` 在 jar / Linux 下取不到，启动 NPE | 改为 `/Img/Empty.png` |
| `startEmptyMove()` 空转 | `while(true){}` 没有 sleep，吃满一个 CPU 核 | 删除该方法及调用（敌人移动本来就在主循环里） |
| 被抓住后没有任何提示 | 线程 break，画面定格，控制台只打印 `E n d !` | 增加 `isGameOver` 标记，画面盖半透明黑并显示 `GAME OVER` |
| 角色是黑色矩形 | 看不出是人还是 bug | 用 `Graphics` 画了一个 40 × 60 的小人（影子、腿、身体、头、帽子） |
| 窗口没有标题、不居中 | 任务栏显示空标题 | 标题「Run! 涂鸦快跑」，`setLocationRelativeTo(null)` |
| 源码是 GBK | GitHub 显示乱码，非 Windows 编译失败 | 全部转 UTF-8，编译统一 `-encoding UTF-8` |

## 新增

| 文件 | 用途 |
| --- | --- |
| `scripts/build.ps1` / `build.sh` | 编译并把 `src/Img` 拷进 classpath |
| `scripts/run.ps1` / `run.sh` | 编译并启动 |
| `scripts/package-exe.ps1` | `jpackage` 打 exe / 免安装 zip |
| `.gitignore` / `.gitattributes` | 忽略构建产物，统一换行符 |
| `images/` | 截图、动画、应用图标 |
| `docs/` | 本套文档 |

## 删除

- `bin/**/*.class`：Eclipse 编译产物，已过时。
- `GamePanel.startEmptyMove()`：空转线程，见上表。

## 没有改的部分

- A\* 的实现、1px 网格、每帧重算整条路径的策略保持原样。
- 场景布局（房子、梯子、门、箱子的坐标）保持原样。
- 命中判定、读条时长、颜料数量保持原样。
- 没有加音效、暂停、重开；想重开就关窗口再启动。