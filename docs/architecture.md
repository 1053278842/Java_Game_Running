# 原理与结构

## 一句话

一个 20ms 一帧的游戏循环：处理输入 → 更新玩家/镜头 → 敌人沿 A\* 路径走一步 → 碰撞与交互判定 → 重绘。

## 类职责

| 类 | 职责 |
| --- | --- |
| `GameFrame` | 窗口，客户区固定 300 × 300（背景图高度） |
| `GamePanel` | 游戏循环、键盘、绘制、胜负判定 |
| `Player` | 位置、速度、惯性衰减 |
| `Empty` | 敌人，用 A\* 追玩家 |
| `Gird` / `GirdPosition` | 把场景铺成 1px 步长的可行走网格 |
| `Building` | 房子、梯子、门、围栏、箭头 |
| `InteractiveBox` / `PigmentBox` | 可搜索的箱子、涂鸦墙、颜料盒 |
| `CollisionBox` | 左右边界、墙体碰撞 |
| `Bar` | 读条进度条 |

## 游戏循环

`GameFrame.main()` 里 `setVisible(true)` 之后调用 `GamePanel.startGame()`，开一个线程：

```java
while (true) {
    Thread.sleep(20);            // 约 50 FPS
    // 1. 敌人沿最近路线走一步
    GirdPosition p = nearestWay.get(nearestWay.size() - 1);
    empty.X = p.getX();
    empty.Y = p.getY() - empty.H;
    nearestWay = afw.getWay(player, empty);
    nearestWay.remove(nearestWay.size() - 1);
    // 2. 碰到玩家就结束
    if (empty.collisionP(player, isCanUsingCollisionBox)) { ... break; }
    // 3. 玩家缓冲、镜头滚动、碰撞箱
    player.delayMove();
    if (Speed != 0 && player.v0 == 0) backMove(player.X);
    if (player.v0 != 0) backMove(Speed);
    // 4. 读条、动画、重绘
    ...
    repaint();
}
```

`Speed` 是当前帧的位移，`v0` 是助跑后的惯性速度，`Player.delayMove()` 每帧做一次衰减。

## A\* 网格怎么来的

`Gird.drawP(road.X, road.X + road.W)`：

1. 一楼：从 `x = 0` 到 `x = 640`，每隔 1px 放一个点，`y = oneFloorGame = 240`；
2. 二楼：同样一条，`y = twoFloorGame = 130`；
3. 梯子：在每把梯子的 x 范围内，从二楼到一楼补一列竖点，敌人才能上下楼；
4. 排除碰撞箱覆盖的点。

`AutoFindWay.getWay(player, empty)`：

- 从 `Gird.allP` 里找与玩家、敌人脚底重合的格子作为 `end` / `begin`；
- 从 `begin` 做四方向扩散，`openList` 去重、`closeList` 记录已扩展；
- 邻居里出现 `end` 就停止，然后沿 `getParent()` 回溯出 `wayList`（玩家 → 敌人）；
- 每帧只取 `wayList` 的倒数第二个点，作为敌人这一帧的位置。

所以敌人是「每帧重算一次全图最短路」，路径平滑但计算量不小；640 × 300 的规模下单帧还能接受，地图再大就会掉帧。

## 镜头与碰撞

`backMove()` 里根据 `Speed` 的符号（右为负、左为正）决定谁动：

- `player.X <= fw / 3`：玩家向右跑，人动、背景不动；
- 超过 `fw / 3`：人固定在 1/3 处，背景反向平移，形成跟随；
- 走到地图左右边界时反过来：背景不动、人动，并用 `CollisionBox` 把人挡在画面内。

## 交互与胜负

- 空格：找 `itabox` 里与玩家重叠的交互物，开始读条（`barTime1 = 1500 / 20 = 75` 帧，约 1.5 秒）。
- 读条完成：如果箱子里有颜料，`getPigmentNum++`，颜料飞向顶部 UI。
- 集齐 3 罐：`isBrushWin = true`，涂鸦墙上方出现上下跳动的箭头。
- 对着涂鸦墙读条完成：`isBrushedWin = true`，画面显示 `Win !`。
- 敌人碰到玩家：`isGameOver = true`，画面盖一层半透明黑并显示 `GAME OVER`。

## 资源加载

`ToolImg.getImg("/Img/xxx.png")` 用 `Class.getResource` 从 classpath 根目录读图，所以：

- 源码运行时，classpath 根是 `build/classes`（脚本会把 `src/Img` 拷进去）；
- 打包成 jar 后，`Img/` 必须在 jar 根目录；
- 路径大小写敏感（jar 内尤其如此），`/img/Empty.png` 是错的，必须是 `/Img/Empty.png`。