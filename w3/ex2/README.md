# 第 8 周 检查硬件映射名称与真机部署

课堂时间 40 分钟，对应练习单 3。本周 MiniOJ 任务重点检验 `HardwareMap` 名称查找与空值处理，真机上的 `INIT`、`START`、松手归零与 `STOP` 行为则在课堂实操环节单独完成物理验证。

## 学习任务

在 `w3/ex2` 的 `Main.java` 中补全 `static DcMotor findTrainingMotor(HardwareMap hardwareMap)`，使用 `tryGet` 查找名为 `Motor` 的已配置 `DcMotor`，找不到时返回 `null`。课上将第 7 周 `BenchMotor` 部署到 `TeamCode` 并结合 Course 3 的 `LinearOpMode` 与 `Motor` 观察真机 INIT、START、松手归零和 STOP。

## 预测与验证

当机器人配置中把电机写成了小写 `motor` 而代码查找 `Motor` 时，先预测 `tryGet` 的返回值和驱动端会打印的状态。运行后确认名称区分大小写。

## 输入与输出

标准输入为一个表示当前硬件配置电机名称的词元，`Main` 会据此构造模拟电机。驱动端调用 `findTrainingMotor` 后，返回非空则输出 `READY`，返回 `null` 则输出 `CHECK_NAME`。运行说明见 [运行与提交说明](../../README.md)。

## 样例

参考 [samples/1.in](samples/1.in) 与 [samples/1.out](samples/1.out)。

输入

```text
motor
```

输出

```text
CHECK_NAME
```

## 课堂任务与验收

| 课堂真机操作 | 应观察到的现象 |
| --- | --- |
| 只按 `INIT` | 看见 `READY`，电机静止 |
| `START` 后短暂推前 | 遥测功率为正且不超过 `0.25`，电机转动时编码器数值变化 |
| 松开摇杆 | 功率回到 `0` |
| 按 `STOP` | `OpMode` 结束，电机归零 |

- 桌面端分别输入 `motor`（输出 `CHECK_NAME`）与 `Motor`（输出 `READY`）验证名称查找与大小写敏感性，随后将注册名改回 `Motor`。
- 课堂真机实操时将第 7 周 `BenchMotor` 放入 `TeamCode` 包并保持 Course 3 的 `@TeleOp`、`waitForStart()` 与 `opModeIsActive()` 流程，在 Driver Hub 核对激活的配置名、端口和电机型号。
- 在老师准备的支架上完成上表四项动作，记录真机编码器起始数值和转动后变化，并与第 7 周对比变化方向和停止行为（真机 tick 数以实测为准）。
