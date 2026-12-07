# 第 7 周 桌面模拟首个 OpMode

课堂时间 40 分钟，对应练习单 3。本周 MiniOJ 任务在桌面模拟环境中运行并检查限幅后的 `BenchMotor` 控制逻辑，把这段 `OpMode` 迁移到 `TeamCode` 上真机运行的工作安排在第 8 周。

## 学习任务

在 `w3/ex1` 的 `Main.java` 骨架中补全 `BenchMotor.benchPower(float stickY)`，复用第 4 周逻辑（`slow` 传 `false`）并将功率限制在 `[-0.25, 0.25]`。骨架沿用 Course 3 的 `LinearOpMode`，桌面驱动已配置 `Motor`。保留单文件中的 `public class Main`。课上只复制 `BenchMotor` 和它使用的 SDK 导入，在 `TeamCode` 另存为 `BenchMotor.java`，添加队伍的包声明并将 `BenchMotor` 声明为 `public`。

## 预测与验证

已知模拟器初始编码器为 `0`，每帧满功率推进 `100` ticks，且在移动前读取编码器。先手算输入 `-0.5 -0.5 0.0` 三帧各自输出的 `encoder` 与最终 `FINAL` 值，再运行核对。

## 输入与输出

标准输入为整数 `n`（`n >= 0`）和 `n` 个 `[-1, 1]` 内的 `float` 值。程序先输出 `status: READY`，随后每帧输出两行 `power: <两位小数>` 与 `encoder: <推进前编码器>`，最后输出 `FINAL <ticks>`。运行说明见 [运行与提交说明](../../README.md)。

## 样例

参考 [samples/1.in](samples/1.in) 与 [samples/1.out](samples/1.out)。

输入

```text
3
-0.5 -0.5 0.0
```

输出

```text
status: READY
power: 0.25
encoder: 0
power: 0.25
encoder: 25
power: 0.00
encoder: 50
FINAL 50
```

## 课堂任务与验收

- 结合上方 `-0.5 -0.5 0.0` 样例核对每步模拟结果，三步功率依次为 `0.25`、`0.25`、`0.00`，每步运行后的编码器读数依次为 `25`、`50`、`50`。
- 测试 `n = 0` 的输入，确认仅输出 `status: READY` 和 `FINAL 0` 两行。另测死区内输入，确认功率为 `0.00`。
- 记录三步结束时的编码器读数，注意 `OpMode` 循环中读取的是移动前的值，而桌面驱动端可在 `step()` 返回后核对每步推进后的数值。
