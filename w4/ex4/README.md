# 第 12 周 运动状态判定与超时保护

课堂时间 40 分钟，对应练习单 4。本周 MiniOJ 任务验证运动取消、到位与超时的状态判定优先级，课堂上在教师提供的零位无负载测试轴上观察对应动作。

## 学习任务

在 `w4/ex4` 的 `Main.java` 中基于给定的 `MoveStatus` 枚举实现 `static MoveStatus moveStatus(boolean cancel, boolean busy, double elapsedSeconds, double timeoutSeconds)`，按优先级判定当前运动状态。课上在教师提供的零位无负载测试轴上验证正常到位与取消动作。

## 预测与验证

先预测当 `cancel` 为 `false`、`busy` 为 `true` 且已用时间恰好等于超时上限 `2.0` 时，应返回 `TIMEOUT` 还是 `MOVING`。再检查 `cancel` 与 `!busy` 同时出现时的优先顺序。

## 输入与输出

标准输入依次为布尔值 `cancel`、`busy` 和两个非负浮点数 `elapsedSeconds`、`timeoutSeconds`。判定优先级为 `cancel` 为真返回 `CANCELLED`，`!busy` 返回 `DONE`，`elapsedSeconds >= timeoutSeconds` 返回 `TIMEOUT`，否则返回 `MOVING`。输出枚举名。运行说明见 [运行与提交说明](../../README.md)。

## 样例

参考 [samples/1.in](samples/1.in) 与 [samples/1.out](samples/1.out)。

输入

```text
false true 2.0 2.0
```

输出

```text
TIMEOUT
```

## 课堂任务与验收

骨架会在老师确认机械零点后清零编码器，使用一次新按键启动 MID 移动。它先设目标 ticks，再切换到 `RUN_TO_POSITION`，最后设置正的限速功率。

| 取消 | `busy` | 已用时间／上限（秒） | 预期状态 |
| --- | --- | --- | --- |
| 否 | 是 | `0.5 / 2.0` | `MOVING` |
| 否 | 否 | `2.0 / 2.0` | `DONE` |
| 是 | 否 | `2.0 / 2.0` | `CANCELLED` |

- 桌面模拟测试四种枚举结果的代表性输入，确认 `elapsedSeconds == timeoutSeconds` 且仍在忙时输出 `TIMEOUT`。
- 课堂真机实操在老师确认机械零点后的无负载测试轴上结合第 5 周 `LiftTarget` 运行，保持测试轴可自由移动。验证一次正常到位（`DONE`）和一次提前取消（`CANCELLED`），超时（`TIMEOUT`）用模拟输入或老师提供的短时限验证，确认前三种结束状态与收到 `STOP` 时均立即归零。
