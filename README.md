# FFFabulous Robotics FTC 编程练习

欢迎来到 FFFabulous Robotics（FTC 19726）的 Java 与机器人编程练习仓库。本仓库按课程讲义（`w0` 到 `w5`）组织题目，每节线下课仍为 40 分钟。

题目编号采用 `wN/exM` 格式，其中 `wN` 代表讲义编号，`exM` 代表该讲义内的第几道练习，不再与课堂周次一一相等。一份讲义通常覆盖 1 到 4 周的课堂内容，点击下方讲义目录即可查看每道题对应的课堂周次。

## 讲义目录

| 讲义 | 主题 | 对应课堂周次 | 练习数量 |
| --- | --- | --- | --- |
| [讲义 0](w0/README.md) | 课前环境准备 | 第 0 周 | 1 |
| [讲义 1](w1/README.md) | Java 基础 | 第 1–4 周 | 4 |
| [讲义 2](w2/README.md) | 机器人对象 | 第 5–6 周 | 2 |
| [讲义 3](w3/README.md) | 第一个 OpMode | 第 7–8 周 | 2 |
| [讲义 4](w4/README.md) | TeleOp 手动控制 | 第 9–12 周 | 4 |
| [讲义 5](w5/README.md) | Autonomous 自动阶段 | 第 13–16 周 | 4 |

第 6 讲义为 Git 使用参考，保存在 [Real-Courses](https://github.com/FFFabulousRobotics/Real-Courses)（本地同级目录为 `../Real-Courses`），本仓库不设对应编程练习或 Gradle 模块。根目录 Gradle 工程包含 `w0` 至 `w5` 以及 [simulator](simulator/README.md)，讲师指南见 [docs/instructor-reference.md](docs/instructor-reference.md)。

## 做题与提交流程

先 Fork 本仓库到个人账号并克隆到本地，确认本地已安装 JDK 21 或 25（项目使用 Gradle Wrapper 9.1.0，无需单独安装 Gradle）。进入对应讲义的题目目录（例如 `w1/ex2/`），阅读 `README.md` 了解题意、输入输出格式和课堂验收，并在默认包（无 `package` 声明）下的 `Main.java` 中编写代码。

每次只修改对应题目的 `Main.java`，不要改动评测脚本、构建配置或公开样例。

## 本地运行与评测

下面以 `w1/ex2` 为例演示常用命令。在 macOS 或 Linux 终端中，可以使用 Gradle 直接运行并输入公开样例进行对比。

```bash
./gradlew --quiet --console=plain :w1:runEx2 < w1/ex2/samples/1.in
```

在 Windows 命令提示符（CMD）中请将 `./gradlew` 替换为 `gradlew.bat`。若使用 PowerShell，建议通过 CMD 执行重定向命令，或者先打包成 JAR 再运行。

你也可以将题目打包为独立 JAR 文件后测试运行。

```bash
./gradlew :w1:ex2Jar
java -jar w1/build/libs/ex2.jar < w1/ex2/samples/1.in
```

将结果与同目录下的公开输出样例对比无误后，提交代码并发起 Pull Request。在 PR 评论区回复以下指令即可触发离线 JSON 评测，每次评论请只包含一个题目 ID。

```text
@minioj-bot run w1/ex2
```
