# 第 5 周 升降目标位置封装

课堂时间 40 分钟，对应练习单 2。本周 MiniOJ 任务通过封装 `LiftTarget` 类管理状态与上限，对应课堂上将机构参数对象化的建模过程。

## 学习任务

在 `w2/ex1` 的 `Main.java` 中基于给定的 `LiftPreset` 枚举实现 `LiftTarget` 类，封装每个升降对象的上限与当前目标，并按指令流输出查询结果。

## 预测与验证

先预测当 `maxTicks` 为 `301` 且执行 `PRESET b MID` 时，整数除法会得到 `150` 还是 `151`。运行后检查操作对象 `a` 时是否保持对象 `b` 的目标不变。

## 输入与输出

标准输入第一行为整数 `q`，随后 `q` 行指令。每个 `id` 为单个词，创建时唯一，其他指令中的对象都已创建。指令包括 `NEW id max`、`SET id ticks`、`PRESET id HOME|MID|HIGH`、`GET id`。`LiftTarget(int maxTicks)` 初始目标为 `0`（`maxTicks > 0`），`setTicks` 将值限制在 `0..max`，`selectPreset` 按 `0`、`max / 2`、`max` 设置，`getTicks` 读取目标。仅 `GET` 指令各占一行输出当前目标值。运行说明见 [运行与提交说明](../../README.md)。

## 样例

参考 [samples/1.in](samples/1.in) 与 [samples/1.out](samples/1.out)。

输入

```text
6
NEW a 600
NEW b 301
PRESET a MID
GET b
GET a
GET b
```

输出

```text
0
300
0
```

## 课堂任务与验收

每个对象有自己的行程上限 `maxTicks` 和目标位置，两个字段都用 `private`。

| 操作 | 预期结果 |
| --- | --- |
| 创建 `a(600)` 和 `b(301)` | 两个目标初始都为 `0` |
| `b.selectPreset(MID)` | `b = 150` |
| `a.setTicks(700)`，`b.setTicks(-5)` | `a = 600`，`b = 0` |

- 自测 `SET` 传入负数与超过 `maxTicks` 的数值，确认目标被夹紧在合法范围内且两个实例互不干扰。
- 展示修改一个对象后两个实例各自的读数，并保留 `LiftTarget` 类代码供第 12 周使用。
