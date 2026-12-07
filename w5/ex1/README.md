# 第 13 周 自主定距行驶与停止检查

课堂时间 40 分钟，对应练习单 5。本周 MiniOJ 任务在模拟环境中验证 `RUN_TO_POSITION` 的循环等待与超时退出，对应课堂上的自主定距停车控制。

## 学习任务

在 `w5/ex1` 的 `Main.java` 中补全 `DriveAuto.awaitTarget(DcMotor left, DcMotor right, ElapsedTime timer)`。骨架已配置 `RUN_TO_POSITION` 与退出归零，完成等待循环。每轮以 `opModeIsActive()` 推进一次检查，再读两侧的 `isBusy()` 和 `timer.milliseconds()`，返回对应结果。`SimRobot` 每步为 `20` ms，满功率推进 `100` ticks。

## 预测与验证

先手算目标为 `50 100`、功率 `0.5`、超时 `40` ms 时，两步后左右编码器是否都能到达目标，以及若在同一帧同时满足到位与超时条件时应优先返回哪个状态。

## 输入与输出

标准输入为五个值，依次为有符号的相对目标 `leftTicks`、`rightTicks`、功率 `power`（`0..1`）、整数 `timeoutMs`（`0..3000`）和 `stopAfterSteps`（`-1` 表示不按 STOP，非负整数表示运行若干步后停止）。判定顺序为先查 STOP 返回 `STOPPED`，再查双侧均不忙返回 `DONE`，最后查耗时达 `timeoutMs` 返回 `TIMEOUT`。输出单行 `结果 左编码器 右编码器`。运行说明见 [运行与提交说明](../../README.md)。

## 样例

参考 [samples/1.in](samples/1.in) 与 [samples/1.out](samples/1.out)。

输入

```text
50 100 0.5 40 -1
```

输出

```text
DONE 50 100
```

## 课堂任务与验收

START 后，骨架以各侧的当前编码器值为基准设置目标位置，并开始计时。

| 场景 | 预期行为 |
| --- | --- |
| 左侧先到，右侧仍在移动 | 继续等待右侧 |
| 两侧正好在时限到位 | `DONE`，两侧功率归零 |
| 过了时限，只有一侧到位 | `TIMEOUT`，两侧功率归零 |
| 中途按 `STOP` | 退出（`STOPPED`），两侧功率归零 |

- 除上方样例外，自测 `stopAfterSteps` 为 `0` 或 `1` 的提前停止用例以及单侧未到位超时的用例，确认同一轮同时到位和到时限记为 `DONE`，所有退出路径均将两侧电机归零，并记录一次模拟超时结果。
- 课堂真机实操在 `@Autonomous` 中复用等待方法，按老师用真机标定的距离、功率与停车带从同一条标线试跑一次，记录左右两侧的目标 ticks 和最终编码器读数。
