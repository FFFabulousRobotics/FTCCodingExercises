# 第 9 周 光束遮挡检测与吸取控制

课堂时间 40 分钟，对应练习单 4。本周 MiniOJ 任务结合数字传感器电平与电机限幅完成吸取控制，对应课堂上的传感器联动实验。

## 学习任务

在 `w4/ex1` 的 `Main.java` 中完善 `Intake` 类。构造方法需将数字通道设为 `INPUT`，`update(boolean enabled, boolean collect, boolean eject)` 复用第 2 周控制策略，并将指令乘以训练上限 `0.25` 后输出到电机。低电平（`beamHigh` 为 `false`）表示光束被挡住。

## 预测与验证

先预测当 `enabled`、`collect`、`eject` 均为 `true` 且 `beamHigh` 为 `false` 时，吸取机构应该停止还是退料。运行样例验证遮挡与退料同时发生时的行为。

## 输入与输出

标准输入第一行为整数 `n`（`n >= 0`），随后 `n` 行每行四个布尔值，依次为 `enabled`、`collect`、`eject`、`beamHigh`。每行输出对应帧的电机功率，保留两位小数，零值输出 `0.00`。运行说明见 [运行与提交说明](../../README.md)。

## 样例

参考 [samples/1.in](samples/1.in) 与 [samples/1.out](samples/1.out)。

输入

```text
4
true true false true
true true false false
true true true false
true false false true
```

输出

```text
0.25
0.00
-0.25
0.00
```

## 课堂任务与验收

| 课堂手柄与遮挡操作 | 预期功率方向 |
| --- | --- |
| 按 A，无遮挡 | 正 |
| A 继续按住，遮挡光束 | 零 |
| 保持遮挡，同时按 A 和 B | 负 |
| 松开两个键 | 零 |

- 确认构造器已将数字通道设为 `INPUT`，并对照上方样例及上表核对四种情况下的功率输出。
- 课堂上机前由老师确认电机正向和功率比例，手柄 A 负责收料、B 负责退料，STOP 时走关闭路径将功率设为 `0`。
- 上机先看遥测确认低电平表示挡住时的实际电平，再用测试卡完成一次遮挡与放开，记录至少两个取样时刻的电平、`blocked` 状态和功率。
