# FTC CyberTech · Into the Deep · Road Runner

CyberTech's FTC Into the Deep (2024–2025) robot code, rewritten in Java on [Road Runner](https://rr.brott.dev/) 1.0.1. It was started on January 15, 2025, the day after the last commit to the earlier, pre-Road-Runner season repo, [FTC-CyberTech-IntoTheDeep](https://github.com/DuckyMaster546/FTC-CyberTech-IntoTheDeep). The project is the FTC SDK 10.1.1 (`FtcRobotController`) with the team's code in `TeamCode`: a mecanum drive, three-dead-wheel localization, the Road Runner tuning OpModes, two-gamepad teleop, and sample and specimen autonomous routines.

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
