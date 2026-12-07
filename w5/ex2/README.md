# 第 14 周 自主动作序列执行器

课堂时间 40 分钟，对应练习单 5。本周是一节桌面课，MiniOJ 任务专注于动作序列控制逻辑的评测，真机上的移动和等待动作会留到后续实验课再实际试跑。

## 学习任务

在 `w5/ex2` 的 `Main.java` 中实现 `static String runRoute(AutoStep[] steps, BooleanSupplier active)`，按顺序执行 `MOVE` 或 `WAIT` 动作序列。`AutoStep.run()` 会记录调用并返回成功与否。真实机器人上的移动与等待扩展在课上结合第 13 周代码讨论，桌面 OJ 仅测序列控制逻辑。

## 预测与验证

先预测当第 2 步返回 `false` 时，第 3 步是否还会被调用，以及当动作数组为空且系统处于激活状态时日志行应当输出什么。

## 输入与输出

标准输入第一行为动作数 `n` 与 `stopAfter`（`-1` 始终激活，非负整数表示调用该次数后变为未激活），随后 `n` 行每行包含动作名 `MOVE` 或 `WAIT` 及成功布尔值。每次执行前先调用 `active.getAsBoolean()`，首次未激活返回 `STOPPED k`，首次动作返回 `false` 返回 `FAILED k`，全部成功或为空返回 `DONE`（`k` 从 `1` 开始）。输出第一行为已调用动作名以空格分隔（无调用则输出 `NONE`），第二行为结果串。运行说明见 [运行与提交说明](../../README.md)。

## 样例

参考 [samples/1.in](samples/1.in) 与 [samples/1.out](samples/1.out)。

输入

```text
3 -1
MOVE true
WAIT false
MOVE true
```

输出

```text
MOVE WAIT
FAILED 2
```

## 课堂任务与验收

老师给两种可调用的动作。移动动作复用第 13 周的代码，等待动作使用 `sleep(ms)` 并在结束后检查是否仍在运行。

| 动作序列 | 预期执行与结果 |
| --- | --- |
| `MOVE, WAIT, MOVE` 全部成功 | 三条依次各执行一次，结果 `DONE` |
| `[]` 且系统处于激活状态 | 无动作执行（日志输出 `NONE`），结果 `DONE` |

- 除上方失败样例外，自测全成功序列、`n = 0` 空序列与 `stopAfter = 1` 中途停止用例，确认日志仅包含已执行的动作。
- 记录失败用例的完整输出日志，并圈出最后一条执行过的动作。
- 选做加练可让 `DriveStep` 和 `WaitStep` 实现同一个 `AutoStep` 接口并保留同一份验收表，使主循环只对每个 `AutoStep` 调用 `run()`。
