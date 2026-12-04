# 常见问题

## 启动就报 `NullPointerException` / 画面全黑

图片没进 classpath。确认 `build/classes/Img/` 存在：

```powershell
powershell -ExecutionPolicy Bypass -File scripts/build.ps1
```

脚本会把 `src/Img` 拷到 `build/classes/Img`。手动编译时别忘了这一步。

## 窗口下面有一条白边 / 上面被裁

2026 年已修：背景图是 640 × 300，窗口客户区现在按背景高度取 300 × 300。旧代码 `setSize(fw + 11, fh)` 的客户区只有约 276px，会裁掉底部；把 `fh` 直接当窗口高度又会多出 40px 白边。

## 敌人不动 / 敌人瞬移

- 敌人每帧从 `nearestWay` 取下一个网格点，正常表现是 1px/帧；
- 如果 `nearestWay` 算不出来（异常），控制台会打印 `。。。`，敌人会停在原地；
- 地图网格靠 `Gird.drawP()` 生成，梯子位置会补竖线；改场景坐标后记得让梯子仍然落在可行走区域。

## 敌人抓不到我 / 游戏太简单

敌人 1px/帧、玩家 2px/帧，直线跑确实追不上。想加难度：把 `AutoFindWay` 每次取的网格点改成一次取 2~3 个，或者提高 `Speed_player` 之外的敌人步进。

## 帧率低、风扇狂转

旧版 `startEmptyMove()` 里有一个 `while(true){}` 空转线程，会吃满一个 CPU 核；2026 年已删除。如果你还在旧代码上，删掉 `GameFrame.main()` 里的 `p.startEmptyMove()` 即可。

## 键盘没反应

`GameFrame` 把 `KeyListener` 加在了 `GamePanel` 上，窗口必须先获得焦点（点一下画面）。用远程桌面或某些输入法时也可能吞键。

## 中文全是方块 / 乱码

源码是 UTF-8，编译脚本已带 `-encoding UTF-8`。控制台乱码是终端代码页问题，改成 UTF-8：

```powershell
chcp 65001
```

## `jpackage` 报 WiX 相关错误

见 [Java_AiFindWay 的排查文档](https://github.com/1053278842/Java_AiFindWay/blob/main/docs/troubleshooting.md) 里「WiX」两节，两个项目的打包方式完全一样：

- 缺 WiX → 脚本自动下载，或 `-Portable` 跳过；
- `ICE39` → `--vendor` 不能是纯数字。

## 双击 exe 没反应

安装包是 per-user 安装，装到 `%LOCALAPPDATA%\GameRunning`；被杀毒拦了就加白名单，或改用免安装 zip。

## 想改窗口大小

窗口客户区 = `GameFrame.fw` × 背景图高度。改 `fw` 后，玩家活动范围、`backMove` 的 1/3 跟随点都会跟着变；背景图是 640 宽，窗口不建议超过 640。