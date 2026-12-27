# FTC CyberTech · Into the Deep · Road Runner

CyberTech's FTC Into the Deep (2024–2025) robot code, rewritten in Java on [Road Runner](https://rr.brott.dev/) 1.0.1. It was started on January 15, 2025, after the earlier, pre-Road-Runner season repo, [FTC-CyberTech-IntoTheDeep](https://github.com/DuckyMaster546/FTC-CyberTech-IntoTheDeep). The project is the FTC SDK 10.1.1 (`FtcRobotController`) with the team's code in `TeamCode`: a mecanum drive, three-dead-wheel localization, the Road Runner tuning OpModes, two-gamepad teleop, and sample and specimen autonomous routines.

The work is spread across three branches. `CompDay` and `MeepMeep` were never merged into `main`, so `main` on its own only has the Road Runner setup, tuning, and teleop.

## Branch guide

| Branch | Last commit | What's there |
| --- | --- | --- |
| [`main`](https://github.com/DuckyMaster546/FTC-CyberTech-IntoTheDeepRR/tree/main) | Jan 19, 2025 · "Tuning would have been done within max 2 hours, right odom is still bad, needs fixing, besides that, paths have started!!" | Initial Road Runner configuration and dead-wheel odometry tuning, plus `TeleOp` and `TeleOpOld`. No autonomous OpModes. |
| [`MeepMeep`](https://github.com/DuckyMaster546/FTC-CyberTech-IntoTheDeepRR/tree/MeepMeep) | Jan 20, 2025 · "4Speci+4Samp+Actions Done, TODO: Put it all together and get the dub, you already know 🧠🤖" | 4-specimen and 4-sample autonomous path planning in a desktop MeepMeep module, a shared `AutoEssentials` subsystem library, and the on-robot `SpeciAuto` (4-specimen) OpMode. |
| [`CompDay`](https://github.com/DuckyMaster546/FTC-CyberTech-IntoTheDeepRR/tree/CompDay) | Jan 26, 2025 · "Last Comp, lets get it" | Final competition code: re-tuned drive and localization constants, non-zero path-following gains, a revised `TeleOp`, slide actions, and sample and emergency autonomous OpModes. |

`MeepMeep` branches from the January 16 tuning commit (`0437bbf`), not from the tip of `main`. Its first commit also carries the same drive, localizer, and teleop changes that `main`'s January 19 commit made, so the Road Runner classes on `MeepMeep` match `main`. `CompDay` branches directly from the tip of `main`.

`MeepMeep` commit history:

- Jan 19, 2025 · "4Speci Auton Route Planning is done. TODO: 4Samp & Actions": adds the `MeepMeepTesting` module with `MeepMeepTesting4Speci` and `MeepMeepTesting4Samp`.
- Jan 20, 2025 · "4Speci+4Samp+Actions Done, TODO: Put it all together and get the dub, you already know 🧠🤖": adds `Auton/AutoEssentials.java` and `Auton/Auton4Speci.java`.

## Architecture

Paths under `TeamCode/src/main/java/org/firstinspires/ftc/teamcode/`.

| Area | Files | Notes |
| --- | --- | --- |
| Drive | `MecanumDrive.java` | Road Runner mecanum drive. Motors are mapped as `LFMotor`, `LBMotor`, `RFMotor`, and `RBMotor`, with the IMU named `imu`. `MecanumDrive` constructs a `ThreeDeadWheelLocalizer`. |
| Localization | `ThreeDeadWheelLocalizer.java`, `Localizer.java` | Three dead-wheel odometry. Which encoder ports it reads changed during the season (see below). `TwoDeadWheelLocalizer.java` is the stock Road Runner class and still looks up placeholder names `par` and `perp`; it is not selected by `MecanumDrive`. |
| Tank drive | `TankDrive.java` | Stock Road Runner tank drive (`left`/`right` motors). Not used by the team's OpModes. |
| Tuning | `tuning/TuningOpModes.java`, `tuning/ManualFeedbackTuner.java`, `tuning/LocalizationTest.java`, `tuning/SplineTest.java` | Road Runner quickstart tuning OpModes, registered in the `quickstart` group: `AngularRampLogger`, `ForwardPushTest`, `ForwardRampLogger`, `LateralPushTest`, `LateralRampLogger`, `ManualFeedforwardTuner`, `MecanumMotorDirectionDebugger`, `DeadWheelDirectionDebugger`, `ManualFeedbackTuner`, `SplineTest`, and `LocalizationTest`. |
| Teleop | `Teleop.java` (`TeleOp`), `TeleopOld.java` (`TeleOpOld`) | Two-gamepad driver control. Comments assign gamepad 1 to Amogh and gamepad 2 to Yash, who drives the mecanum chassis with the sticks. Gamepad 1's triggers run the vertical slides (`LLinear`, `RLinear`). Timed servo sequences handle grab-to-prescore, transfer-to-score, and returning the claw to its init position. |
| Autonomous (`MeepMeep`, `CompDay`) | `Auton/AutoEssentials.java` | Shared base class for the autonomous OpModes. It maps the drive motors, slide motors, and servos, and wraps arm, intake, claw, and slide positions as Road Runner `Action`s. |
| Path planning (`MeepMeep` only) | `MeepMeepTesting/` | Desktop [MeepMeep](https://github.com/NoahBres/MeepMeep) 0.1.6 module that draws planned paths on the Into the Deep field. |

### Hardware names

From the `hardwareMap` lookups and the port comments in `Teleop.java` on `main`:

| Config name | Used for |
| --- | --- |
| `LFMotor`, `LBMotor`, `RFMotor`, `RBMotor` | Mecanum drive motors. The comments label `LBMotor` as left odometry and `LFMotor` as center odometry. |
| `LLinear` | Commented as right odometry on `main`; read by `ThreeDeadWheelLocalizer` on `main` and `MeepMeep`. `AutoEssentials` also maps it as the left vertical slide. |
| `RLinear` | Commented as the slides encoder; the right vertical slide motor in teleop and `AutoEssentials`. Read by `ThreeDeadWheelLocalizer` on `CompDay`. |
| `SLeft`, `SRight` | Scissor servos |
| `LBARotation`, `RBARotation` | Left and right big arm rotation servos |
| `SARotation` | Small arm rotation servo |
| `CWRotation` | Outtake claw servo |
| `IClaw`, `IWrist`, `LIRotation`, `RIRotation` | Intake claw, intake wrist, and left and right intake rotation servos |

Odometry encoder ports by commit:

| Commit | `par0` | `par1` | `perp` |
| --- | --- | --- | --- |
| Jan 16, 2025 (`0437bbf`) | `LBMotor` | `RBMotor` | `RLinear` |
| `main` and `MeepMeep` | `LBMotor` | `LLinear` | `LFMotor` |
| `CompDay` | `LBMotor` | `RLinear` | `LFMotor` |

### `main`: configuration and tuning

`main` holds the Road Runner setup and the results of tuning. The January 16 commit filled in the three dead-wheel offsets. The January 19 commit then updated the drive model values (`inPerTick`, `lateralInPerTick`, `trackWidthTicks`), the feedforward values (`kS`, `kV`), and the dead-wheel offsets, and moved the odometry encoder ports. The path controller gains (`axialGain`, `lateralGain`, `headingGain` and their velocity terms) are still `0.0` on `main`.

### `MeepMeep`: 4-specimen and 4-sample planning

- `MeepMeepTesting4Speci` simulates a 4-specimen route: preload and two pushes, then three scoring cycles between the pickup spot and the submersible bar, then park.
- `MeepMeepTesting4Samp` simulates a 4-sample route: preload, two scoring trips to the spike-mark samples, one more score, then park across the field. There is no on-robot 4-sample OpMode on this branch.
- `Auton4Speci` (`SpeciAuto`) is the on-robot 4-specimen routine. It starts at `(9, -63, 270°)` and runs `hangPreload`, `push2BlocksPickup1`, `hang2`, `pickup2`, `hang3`, `pickup3`, `hang4`, and `park` as a `SequentialAction`. Most slide and claw actions inside those paths are commented out; the hang steps call `placeSpecimen()`.

### `CompDay`: final competition code

- Drive and localization were re-tuned: new `inPerTick`, `lateralInPerTick`, `trackWidthTicks`, `kS`, `kV`, and `kA`, and new dead-wheel offsets. The path controller gains are no longer zero (`axialGain` 1.9, `lateralGain` 2.1, `headingGain` 1.7, `headingVelGain` 0.74).
- `TeleOp` drives through `MecanumDrive.setDrivePowers` instead of setting wheel powers directly, and adds gamepad 1 d-pad controls and a specimen placement sequence.
- `AutoEssentials` gains slide actions (`moveMotorsToPositionUp`, `moveMotorsToPositionDown`) and step-by-step `grabToPreAction` and `transferToScoreAction` sequences. FTCLib (`org.ftclib.ftclib:core:2.0.1`) is added as a dependency.
- Autonomous OpModes, all in group `2ndComp`:

| OpMode | Class | What it runs |
| --- | --- | --- |
| `AutonSampPrayToAllah` | `AutonSamp` | Sample-side routine starting at `(-40, -64, 0°)`. `preLoad`, `twoScore`, `oneScore`, and `park` are defined, but only `preLoad` is passed to `Actions.runBlocking`. |
| `SampAutoEmergen` | `Auton3SampEmergen` | Sample-side emergency routine starting at `(-40, -63, 90°)`. It drives a push-and-park path (`emergency`); the scoring actions are defined but not run. |
| `SpeciAutoEmergen` | `Auton3SpeciEmergen` | Specimen-side emergency routine starting at `(27, -63, 90°)`. It drives a path of strafes along the specimen side and then parks. |
| `test` | `test` | Slide test: raises the slides by 1000 ticks. The driving path is commented out. |

## Limitations and current status

- **Branches kept separate.** `CompDay` and `MeepMeep` were never merged into `main`. The autonomous code only exists on those branches, and the 4-specimen OpMode on `MeepMeep` is not on `CompDay`.
- **Odometry problems during tuning.** The January 16 commit says encoder readings disagreed because the expansion hub kept disconnecting, and that tuning might need to be redone after the hub was fixed. The January 19 commit says the right odometry encoder was "still bad, needs fixing."
- **Odometry and slide ports overlap.** `AutoEssentials` maps `LLinear` and `RLinear` as the vertical slide motors. `ThreeDeadWheelLocalizer` reads `LLinear` on `main` and `MeepMeep`, and `RLinear` on `CompDay`. On `CompDay`, the `Teleop.java` comments still label `LLinear` as right odometry and `RLinear` as the slides encoder, which does not match the localizer code.
- **Unfinished autonomous pieces on `MeepMeep`.** The slide target heights in `AutoEssentials` are placeholders (`10`), the slide-move actions wait on `lowBarHeight` whatever their target, `placeSpecimen()` only sets the right slide motor power, and `initSubsystems()` sets the left slide's direction on the line meant for the right slide. The commit message leaves "Put it all together" as a TODO.
- **Partial routines on `CompDay`.** `AutonSamp` runs only its preload step, and the two emergency routines only push samples and park. The FTCLib `PIDController` in `AutoEssentials` is created with all gains at `0` and is not used by the slide actions. `tuning/PIDFMotorController.java` and `tuning/PIDF_Slides.java` are fully commented out.
- **`TeleOpOld` has no hardware names.** Every `hardwareMap` lookup in `TeleopOld.java` uses an empty string, so it cannot initialize on the robot as committed.
- **Archived season code.** This is the 2024–2025 competition codebase, last changed on January 26, 2025.

## Repository layout

```text
FTC-CyberTech-IntoTheDeepRR/
├── FtcRobotController/          # FTC SDK 10.1.1 robot controller module
├── TeamCode/
│   └── src/main/java/org/firstinspires/ftc/teamcode/
│       ├── MecanumDrive.java, TankDrive.java
│       ├── Localizer.java, ThreeDeadWheelLocalizer.java, TwoDeadWheelLocalizer.java
│       ├── Teleop.java, TeleopOld.java
│       ├── tuning/              # Road Runner quickstart tuning OpModes (+ commented-out PIDF files on CompDay)
│       ├── messages/            # Road Runner dashboard message classes
│       └── Auton/               # MeepMeep and CompDay only: AutoEssentials and autonomous OpModes
├── MeepMeepTesting/             # MeepMeep branch only: desktop path planning
├── build.gradle, settings.gradle
└── LICENSE                      # FIRST license (BSD-style)
```

## Credits

- Daksh Jain ([@DuckyMaster546](https://github.com/DuckyMaster546)): author of every commit in this repository.
- [@aditya-v0921](https://github.com/aditya-v0921): contributor on the earlier season repo, [FTC-CyberTech-IntoTheDeep](https://github.com/DuckyMaster546/FTC-CyberTech-IntoTheDeep).
- Aadith: CyberTech teammate.
- Built on the [FTC SDK](https://github.com/FIRST-Tech-Challenge/FtcRobotController) and [Road Runner](https://rr.brott.dev/), with [FTC Dashboard](https://acmerobotics.github.io/ftc-dashboard/) for tuning, [MeepMeep](https://github.com/NoahBres/MeepMeep) for path planning, and [FTCLib](https://ftclib.org/) on `CompDay`.
