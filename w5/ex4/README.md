# 第 16 周 比赛阶段状态机与结课验收

本节安排 40 分钟，在桌面 MiniOJ 模型中校验事件执行顺序，并在课堂实操中完成实机上的 Autonomous 与 TeleOp 演示、一项边界测试及交接记录。

## 学习任务

在 `w5/ex4` 的 `Main.java` 中完成 `RunSequence.accept(String event)` 状态机，根据输入事件推进并返回当前 `Phase`。桌面 OJ 仅检验单程序内的状态流转；课上另需在真机上分别演示已完成的 Autonomous 与 TeleOp、一个边界情况及交接记录。

## 预测与验证

先手算初始状态为 `IDLE` 时依次收到 `AUTO`、`TELEOP`、`DONE`、`TELEOP`、`STOP`、`AUTO`、`RESET` 后的每一步状态，注意非法转移是否会改变当前状态，以及 `STOP` 后只有 `RESET` 能回到 `IDLE`。

## 输入与输出

标准输入为事件总数 `n`（`n >= 0`）与 `n` 个事件词元，取自 `AUTO`、`DONE`、`FAIL`、`TELEOP`、`STOP`、`RESET`。`STOP` 在任何状态都转为 `STOPPED`。其余按下表切换，未列出的组合保持原状态。

| 当前状态 | 事件 | 下一状态 |
| --- | --- | --- |
| `STOPPED` | `RESET` | `IDLE` |
| `IDLE` | `AUTO` | `AUTONOMOUS` |
| `AUTONOMOUS` | `DONE` | `READY` |
| `AUTONOMOUS` | `FAIL` | `STOPPED` |
| `READY` | `TELEOP` | `TELEOP` |

每处理一个事件输出一行当前状态名。运行说明见 [运行与提交说明](../../README.md)。

## 样例

参考 [samples/1.in](samples/1.in) 与 [samples/1.out](samples/1.out)。

输入

```text
7
AUTO TELEOP DONE TELEOP STOP AUTO RESET
```

输出

```text
AUTONOMOUS
AUTONOMOUS
READY
TELEOP
STOPPED
STOPPED
IDLE
```

## 课堂任务与验收

- 桌面端除上方样例外，测试 `n = 0` 以及在 `READY` 状态直接收到 `RESET` 的情况，确认未定义转移不会破坏当前状态。
- 课堂实机验收在 Driver Hub 分别选择并启动自主模式（运行第 14 周短脚本串联低速移动与等待后停住）与手动模式（使用第 10 周驾驶接入第 9 周吸取机构或第 11 周夹爪任选其一），确认自主完成后底盘归零、手动可从标线走出短直线并操控所选机构。
- 边界测试从吸取时传感器被挡住、舵机按键保持按住、自主途中按 `STOP` 三项中任选一项，演示前先说出预期结果。
- 交接时保存所属赛季分支上的代码、所用设备名和一条真实试跑记录让另一组复述重现步骤，并用一分钟口头说明复用了哪段旧代码、哪次观察证明其真机有效以及边界测试结果。
