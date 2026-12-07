# FTC 编程 16 周带课安排

本文档是 FTC 编程课的每周练习与硬件对照参考，对应共 16 节、每节 40 分钟的正式课堂。各周编程题面与入口索引见 [每周练习索引](../README.md)，完整课程讲义与带课指南请以 [Real-Courses](https://github.com/FFFabulousRobotics/Real-Courses) 仓库为准。

## 和 Real-Courses 一起用

| Real-Courses | 用在哪几周 | 课堂衔接 |
| --- | --- | --- |
| [Course 0 环境配置][course0] | 课前 | 让每组至少有一台已能构建练习仓库、打开赛季 Android Studio 工程的电脑。桌面练习的 Gradle 任务使用 JDK 21 或 25。 |
| [Course 1 Java 基础语法速通][course1] | 1–4 | 按需回看变量、条件、循环和运算符。先读测试用例，再写一个小方法。 |
| [Course 2 对象和类][course2] | 5–6、9、14 | 先用两个 `LiftTarget` 重做课里的双对象追踪，再把构造方法用在吸取机构上。已经掌握接口的组可做第 14 周加练。 |
| [Course 3 上机实操][course3] | 7–16 | 沿用 `LinearOpMode`、硬件配置名、INIT、START、STOP 和烧录流程。第 7–8 周把课里的 `Motor` 用作第一台电机。 |
| [Course 4 Git 与 GitHub][course4] | 1、8、15–16 | 第 1 周做一次小提交，第 8 周保留真机通过的版本，第 15–16 周把改动及测试记录提交到组内约定分支。真机代码进当赛季仓库。 |

## 每周 40 分钟怎么用

| 场合 | 时间安排 |
| --- | --- |
| 电脑课，第 1–7 周和第 14 周 | 5 分钟看任务，8 分钟手算或追踪样例，16 分钟写代码，8 分钟跑用例，3 分钟提交结果。 |
| 真机课，第 8–13 周和第 15–16 周 | 5 分钟看当天设备与验收，7 分钟用模拟器或纸面预测，10 分钟改一处功能，15 分钟轮换上机，3 分钟记录结果。 |

两到三人一组，一人写代码，一人读测试和观察遥测。上机时指定一人掌握 Driver Hub 的 STOP，其他人观察并记录。只有一台机器人时，让各组先在电脑上通过样例，再轮流上机跑一个指定用例。第 15 周共用同一份试跑表，全班合计跑 A、B 各三次。

## 周次和验收

| 周 | 本节只做一件事 | 下课前看到的结果 | 桌面评测 |
| --- | --- | --- | --- |
| [1](../w1/ex1/README.md#课堂任务与验收) | 把编码器计数换算成整圈数和到下一圈所需 ticks | 恰好整圈时第二项为 0。 | [w1/ex1](../w1/ex1/README.md) |
| [2](../w1/ex2/README.md#课堂任务与验收) | 写吸取、电机反转和停止的优先规则 | 启用时同时按收和退会选退料，禁用时始终为 0。 | [w1/ex2](../w1/ex2/README.md) |
| [3](../w1/ex3/README.md#课堂任务与验收) | 从电流记录数出超阈值的采样 | 等于阈值和空数组都通过。 | [w1/ex3](../w1/ex3/README.md) |
| [4](../w1/ex4/README.md#课堂任务与验收) | 把摇杆值变为可用功率 | 中心区为 0，推前为正，慢速生效。 | [w1/ex4](../w1/ex4/README.md) |
| [5](../w2/ex1/README.md#课堂任务与验收) | 写有上下限的 `LiftTarget` | 同时创建两个对象，修改其中一个。 | [w2/ex1](../w2/ex1/README.md) |
| [6](../w2/ex2/README.md#课堂任务与验收) | 从多个 `RouteTrial` 对象选出最好的路线 | 并列时保留输入中先出现的一条。 | [w2/ex2](../w2/ex2/README.md) |
| [7](../w3/ex1/README.md#课堂任务与验收) | 在模拟器里接上 Course 3 的 `Motor` | 推前两步、松手一步，模拟编码器停在 50。 | [w3/ex1](../w3/ex1/README.md) |
| [8](../w3/ex2/README.md#课堂任务与验收) | 部署同一份 TeleOp，定位配置名问题 | 在真机上用遥测和实物确认 INIT、驱动、回中和 STOP。 | [w3/ex2](../w3/ex2/README.md) |
| [9](../w4/ex1/README.md#课堂任务与验收) | 把第 2 周逻辑接到吸取机构和光束传感器 | 遮挡时停止继续吸入，仍能退料。 | [w4/ex1](../w4/ex1/README.md) |
| [10](../w4/ex2/README.md#课堂任务与验收) | 把前后与转向合成为左右轮功率 | 能低速走直线、原地转向，回中后停止输出。 | [w4/ex2](../w4/ex2/README.md) |
| [11](../w4/ex3/README.md#课堂任务与验收) | 让夹爪每次新按键只切换一次 | 按住三次循环，夹爪只切换一次。 | [w4/ex3](../w4/ex3/README.md) |
| [12](../w4/ex4/README.md#课堂任务与验收) | 给测试轴加一次带超时的编码器定位 | 到位、超时、取消都能停电机，并显示不同结果。 | [w4/ex4](../w4/ex4/README.md) |
| [13](../w5/ex1/README.md#课堂任务与验收) | 让底盘 Autonomous 走一小段距离 | 两侧都到位才通过，请求 STOP 时退出。 | [w5/ex1](../w5/ex1/README.md) |
| [14](../w5/ex2/README.md#课堂任务与验收) | 按顺序运行自主动作 | 普通动作按顺序执行，失败后退出且停电机。 | [w5/ex2](../w5/ex2/README.md) |
| [15](../w5/ex3/README.md#课堂任务与验收) | 重复试跑并选路线 | 两条路线各有三次记录，能解释选哪条。 | [w5/ex3](../w5/ex3/README.md) |
| [16](../w5/ex4/README.md#课堂任务与验收) | 完成一次小型机器人演示 | 两个 OpMode 都能运行，另展示一个边界用例。 | [w5/ex4](../w5/ex4/README.md) |

## 备课和交付

- **第 1–6 周**先按练习单手算，再补全题目 `Main.java` 里的待实现方法。用仓库提供的样例输入跑程序。从上表进入每周 README，核对题号、样例和提交方式。
- **第 7 周**从 `w3/ex1/Main.java` 开始。学生完成控制方法，再把 OpMode 用到真机课。其余模拟课可以复用该驱动结构。
- **第 8 周前**准备可打开并能烧录的赛季 `TeamCode` 工程、已配对的 Driver Hub 与 Control Hub、一只手柄和已标好配置名的设备。提前练一遍短跑。教师应能在课堂上切回一份已知可用的控制程序。上机参照 Course 3 的设备配置与烧录步骤。 [FIRST Android Studio 指南][first-opmode]
- **第 9–13 周**先准备可运行的骨架，将初始化、设备方向、循环和清理放好，学生只改当周标出的控制方法。第 9 周准备可遮挡的数字输入，第 10 与 13 周需要有标线的小块空地，第 11 周准备位置舵机，第 12 周用卸载或固定的测试轴。电机测试先放在稳固支架上，车轮和传动件周围留空，再进行有教师看护的低速地面试跑。用实际设备测量舵机位置、机械行程和停车误差。 [电机与编码器][first-motor] · [舵机控制][first-servo]
- **检查方式**每周交一条代表性样例。写出输入、预期和实测。真机课再附一次边界观察，比如松手、传感器遮挡、超时或按 STOP。第 16 周以任务完成、异常停止、能说明测试依据这三项验收。

### 第 7 周从模拟器转到真机

[第 7 周的骨架](../w3/ex1/Main.java) 包含 `BenchMotor` 和桌面驱动。学生在 `BenchMotor` 内补全 `benchPower`，可用 `./gradlew --quiet --console=plain :w3:runEx1 < w3/ex1/samples/1.in` 检查步进输出。

第 8 周将 `BenchMotor` 和它使用的 FTC SDK 导入另存为 `BenchMotor.java`。在 `TeamCode` 文件中加队伍的包声明并将 `BenchMotor` 声明为 `public`。桌面的 `Main` 和 `SimRobot` 留在练习项目。到 Driver Hub 确认当前配置的设备名为 `Motor`。

### 第 9–14 周发给学生的接口

在第 7 周的 `runOpMode()` 骨架上换硬件和学生要填的方法。第 5 周可以把 `enum LiftPreset { HOME, MID, HIGH }` 发下去，让学生把时间留给对象的状态和方法。

| 周 | 老师预先接好的部分 | 留给学生的空位 |
| --- | --- | --- |
| 9 | 查询电机和数字输入，跑循环，清理时归零 | `Intake` 的构造和 `update()`。提供第 2 周的 `intakeCommand()`。 |
| 10 | 查询左右电机并配置方向，读取摇杆，应用课堂功率比例 | `double[] mix(double forward, double turn)` |
| 11 | 查询位置舵机并校准开关目标。START 时把当前 A 传给状态变量，循环中把布尔结果换成舵机目标 | `boolean updateClaw(boolean pressed)` |
| 12 | 在测试轴上确认零点。给 MID 移动做按键边沿、计时和输出清理 | `MoveStatus moveStatus(boolean cancel, boolean busy, double elapsedSeconds, double timeoutSeconds)` |
| 13 | 查询左右电机、配置方向、给定测量过的 ticks 和限速，在外层 `finally` 归零 | 下面定位方法里的等待循环和退出原因 |
| 14 | 给可调用的移动和等待动作，另给可记录调用顺序的假动作 | 依次执行动作并在首次失败时终止的循环 |

定位代码放在第 13 周的 `LinearOpMode` 中。老师按工位设定 `ticks`、`power` 和 `timeoutSeconds`，从 `waitForStart()` 之后调用。两侧电机以已经配置好的正方向为前进方向。

```java
String driveToTarget(DcMotor left, DcMotor right, int ticks,
                     double power, double timeoutSeconds) {
    left.setTargetPosition(left.getCurrentPosition() + ticks);
    right.setTargetPosition(right.getCurrentPosition() + ticks);
    left.setMode(DcMotor.RunMode.RUN_TO_POSITION);
    right.setMode(DcMotor.RunMode.RUN_TO_POSITION);
    ElapsedTime timer = new ElapsedTime();
    try {
        left.setPower(power);
        right.setPower(power);
        // TODO: 根据 opModeIsActive()、左右电机 isBusy() 和计时结果退出。
        return "TODO";
    } finally {
        left.setPower(0.0);
        right.setPower(0.0);
    }
}
```

## ENGR1510J 选题

| Canvas 原题 | 取用的部分 | 放在课程哪里 |
| --- | --- | --- |
| [HW1 Ex. 4 跑道圈数][h1] | 整除、余数和恰好一圈 | 第 1 周算编码器圈数 |
| [HW2 Ex. 1 闰年][h2] | 有优先级和例外条件的判断 | 第 2、9 周吸取策略 |
| [HW6 Ex. 1 阈值筛选][h6] | 单次扫描，处理重复值和阈值边界 | 第 3 周电流日志 |
| [HW5 Ex. 3 字符串计数][h5] | 计数。将句中子串换成课上更容易检查的完整事件名 | 第 3 周加练 |
| [HW1 Ex. 6 批量单位转换][h1] | 批量数值映射 | 第 4 周先做单笔摇杆映射，附加练习再处理整段输入 |
| [HW7 Ex. 5 成绩类][h7] | 通过不同操作更新同一对象，再读出状态 | 第 5 周升降预设 |
| [HW3 Ex. 3 库存结构][h3] | 记录成组数据，选出数量最大的一项 | 第 6、15 周路线成绩 |
| [HW8 Ex. 1 输入顺序处理][h8] | 按原顺序依次处理。Java 练习只需要一组动作和一次遍历 | 第 14 周自主动作序列 |
| [HW8 Ex. 2 类的实现][h8] | 把小对象组合成较大的程序 | 第 14 周用 `AutoStep` 接口实现的加练 |

[course0]: https://github.com/FFFabulousRobotics/Real-Courses/blob/04edb20fcd4aba4d8eec0122b9f8bdf01d1b648d/Course%200/Real%20Course%200.md
[course1]: https://github.com/FFFabulousRobotics/Real-Courses/blob/04edb20fcd4aba4d8eec0122b9f8bdf01d1b648d/Course%201/Real%20Course%201.md
[course2]: https://github.com/FFFabulousRobotics/Real-Courses/blob/04edb20fcd4aba4d8eec0122b9f8bdf01d1b648d/Course%202/Real%20Course%202.md
[course3]: https://github.com/FFFabulousRobotics/Real-Courses/blob/04edb20fcd4aba4d8eec0122b9f8bdf01d1b648d/Course%203/Real%20course%203.md
[course4]: https://github.com/FFFabulousRobotics/Real-Courses/blob/04edb20fcd4aba4d8eec0122b9f8bdf01d1b648d/Course%204/Real%20Course%204.md
[first-opmode]: https://ftc-docs.firstinspires.org/en/latest/programming_resources/tutorial_specific/android_studio/creating_op_modes/Creating-and-Running-an-Op-Mode-%28Android-Studio%29.html
[first-motor]: https://ftc-docs.firstinspires.org/en/latest/tech_tips/tech-tips/tech-tip-motor-modes/tech-tip-motor-modes.html
[first-servo]: https://ftc-docs.firstinspires.org/en/latest/programming_resources/tutorial_specific/android_studio/controlling_a_servo/Controlling-a-Servo-%28Android-Studio%29.html
[h1]: https://oc.sjtu.edu.cn/courses/97799/assignments/427173
[h2]: https://oc.sjtu.edu.cn/courses/97799/assignments/427174
[h3]: https://oc.sjtu.edu.cn/courses/97799/assignments/427175
[h5]: https://oc.sjtu.edu.cn/courses/97799/assignments/427177
[h6]: https://oc.sjtu.edu.cn/courses/97799/assignments/427178
[h7]: https://oc.sjtu.edu.cn/courses/97799/assignments/427179
[h8]: https://oc.sjtu.edu.cn/courses/97799/assignments/427180
