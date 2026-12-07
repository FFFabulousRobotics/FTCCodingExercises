# FTC Java 模拟环境

在电脑上用 FTC SDK 的 Java 包名、类型、字段和方法练习编写 `OpMode` 和 `LinearOpMode`。Gradle 可使用 JDK 21 或 25 编译模拟库。

## 构建

从 `FTCCodingExercises` 仓库根目录运行以下命令。

```sh
./gradlew :simulator:build
```

库文件为 `simulator/build/libs/simulator.jar`。周练习通过 Gradle 依赖 `:simulator`，可以在 `Main.java` 中导入下面的类型。运行练习仍使用对应的 Gradle 任务或可执行 JAR。

## 练习用的 FTC SDK 接口

| FTC SDK 类型 | 模拟环境支持的字段和方法 |
| --- | --- |
| `com.qualcomm.robotcore.eventloop.opmode.OpMode` | `init()`、`init_loop()`、`start()`、`loop()`、`stop()`、`requestOpModeStop()`、`getRuntime()` |
| `com.qualcomm.robotcore.eventloop.opmode.LinearOpMode` | `runOpMode()`、`waitForStart()`、`opModeIsActive()`、`opModeInInit()`、`isStopRequested()`、`idle()`、`sleep(long)` |
| `com.qualcomm.robotcore.hardware.HardwareMap` | 按配置名和类型 `get()` 或 `tryGet()`，也可通过 `dcMotor`、`servo` 和 `digitalChannel` 查找设备。 |
| `com.qualcomm.robotcore.hardware.Gamepad` | `gamepad1` 和 `gamepad2` 的按键、摇杆、方向键、扳机和肩键。 |
| `com.qualcomm.robotcore.hardware.DcMotor` | 功率、方向、编码器、`RunMode`、`setTargetPosition(int)`、`isBusy()` |
| `com.qualcomm.robotcore.hardware.DcMotorEx` | `getCurrent(CurrentUnit.MILLIAMPS)` 返回毫安读数。 |
| `com.qualcomm.robotcore.hardware.Servo` | `setPosition(double)`、`getPosition()`、`setDirection()`、`scaleRange()` |
| `com.qualcomm.robotcore.hardware.DigitalChannel` | `setMode(DigitalChannel.Mode.INPUT)`、`getState()`。模拟光束传感器被挡住时为低电平。 |
| `com.qualcomm.robotcore.util.ElapsedTime` | `reset()`、`seconds()`、`milliseconds()` 等。OpMode 内按模拟时钟计时。 |
| `org.firstinspires.ftc.robotcore.external.Telemetry` | `addData(caption, value)`、`addData(caption, format, args)`、`update()` |

## 配置和运行

`ftcsim.SimRobot` 是桌面练习的驱动端。它为传入的 OpMode 提供两个手柄、遥测及硬件映射，默认注册 `intake`、`lift` 和 `beamBreak`。将构造方法的第二个参数传为 `false` 可从空配置开始。初始化前用 `addMotor(name)`、`addServo(name)` 和 `addDigitalChannel(name)` 注册设备，名称与 OpMode 内 `hardwareMap` 查询时使用的名称一致。

1. 调用 `SimRobot.init()`。需要推进初始化循环时，调用 `initLoop()`。
2. 调用 `start()`。每步前可以设置手柄字段，或用 `setMotorCurrentMilliamps()`、`setDigitalInput()` 和 `setBeamBlocked()` 提供传感器输入。
3. 调用 `step()`，推进一次迭代式 `loop()` 或推进线性 OpMode 到下一次 `opModeIsActive()`、`idle()` 或 `sleep()` 检查点。每步推进 20 毫秒模拟时间，电机满功率时移动 100 ticks。`RUN_TO_POSITION` 到达目标时停止增加编码器位置。
4. 调用 `stop()`，结束 OpMode 并将电机功率设为零。在线性 OpMode 返回或程序请求停止时，驱动端也会停止电机。

模拟采用固定步长。电流和数字输入由练习提供，电机模型按功率和目标位置更新编码器。线性 OpMode 的循环应调用上述检查点，让驱动端可以推进时间和处理停止。
