# 第 2 周 吸取机构优先级控制

课堂时间 40 分钟，对应练习单 1。本周 MiniOJ 任务用布尔条件梳理吸取指令优先级，对应课堂上对操控冲突判定的讨论。

## 学习任务

在 `w1/ex2` 的 `Main.java` 中实现静态方法 `static int intakeCommand(boolean enabled, boolean collect, boolean eject, boolean blocked)`。已提供的 `main` 读取四个布尔值并打印指令。

## 预测与验证

先预测当 `enabled`、`collect`、`eject`、`blocked` 全为 `true` 时，机构应当吸取、停止还是退料。写完后对照分支顺序检查是否先判断 `enabled` 再判断 `eject`。

## 输入与输出

标准输入为四个以空白分隔的小写布尔值 `true` 或 `false`，依次对应 `enabled`、`collect`、`eject`、`blocked`。规则优先级为未启用返回 `0`，退料优先返回 `-1`，吸取请求且未被挡住（`!blocked`）返回 `1`，其余返回 `0`。输出单个整数。运行说明见 [运行与提交说明](../../README.md)。

## 样例

参考 [samples/1.in](samples/1.in) 与 [samples/1.out](samples/1.out)。

输入

```text
true true true true
```

输出

```text
-1
```

## 课堂任务与验收

| `enabled` | `collect` | `eject` | `blocked` | 预期输出 |
| --- | --- | --- | --- | --- |
| `false` | `true` | `true` | `false` | `0` |
| `true` | `true` | `false` | `true` | `0` |
| `true` | `true` | `false` | `false` | `1` |
| `true` | `false` | `false` | `false` | `0` |

- 用 `enabled` 为 `false` 且 `eject` 为 `true` 的输入自测，确认禁用时退料请求仍返回 `0`。
- 保留 `intakeCommand` 方法，第 9 周课堂实操会把它接到真机传感器和电机。
