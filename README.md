# CART3R Trigger Assist — Minecraft Java 26.2

Client-side Fabric project for use only on a private server whose owner has explicitly permitted automated attacks.

## Implemented in source

- F4 toggle.
- G toggle intended for a PojavLauncher on-screen keyboard control.
- Starts disabled.
- Only considers a living entity under the crosshair.
- Requires the vanilla attack cooldown to be fully charged.
- Requires a basic falling/critical-hit window.
- Uses the normal client game-mode attack call; no custom packets or server bypass.

## Exact target matrix

- Minecraft Java: 26.2
- Fabric Loader: 0.19.3
- Fabric API: 0.161.0+26.2
- Fabric Loom: 1.17.0
- Gradle: 9.5.1
- Java toolchain: 25

Fabric's 26.2 guidance specifies Loom 1.17, Gradle 9.5.1 and Loader 0.19.3. The 26.2 Fabric API build is set to 0.161.0+26.2.

## Build

The included GitHub Actions workflow builds the project with Java 25 and Gradle 9.5.1. Push this folder to a GitHub repository, then open Actions and run **Build CART3R Fabric mod**. Download the generated artifact from the completed run.

The resulting JAR is expected in `build/libs/`.

## Pojav touch toggle

The mod registers G as a normal Minecraft key mapping. In the Pojav control editor, add an on-screen keyboard button that sends **G**, label it `TRIGGER`, and save the layout. F4 remains the keyboard toggle.

This is a launcher-provided touch control, not a custom in-game draggable HUD widget.

## Critical-hit limitations

The falling test is a conservative client-side approximation, not a guarantee. Minecraft's server and combat rules decide whether an attack is a critical hit. Server plugins, latency, target type, enchantments, and game rules can affect the outcome.

## Compatibility and verification status

This package is **source code**, not a compiled JAR. It has not been compiled or run on an Android device in this environment. A successful GitHub Actions build verifies compilation; an actual Pojav test is still needed to verify runtime/input compatibility on the target phone.

Note: the original PojavLauncher project is discontinued; its community-maintained legacy releases and successor ecosystem have continued separately. Confirm the exact launcher build and Java 25 runtime available on your device before installing.
