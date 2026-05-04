# CLAUDE.md

## Project Overview
Android app built with Kotlin. Single-module project (`app`).

## Tech Stack
- **Language:** Kotlin 1.9.0
- **Android Gradle Plugin:** 8.1.3
- **Min SDK:** 24 | **Target SDK:** 33
- **UI:** XML layouts with View Binding
- **Navigation:** Jetpack Navigation Component
- **Package:** `com.example.test`

## Project Structure
```
app/src/main/java/com/example/test/
  MainActivity.kt       — Host activity with toolbar and nav controller
  FirstFragment.kt      — Counter screen (- / + buttons)
  SecondFragment.kt     — Second screen

app/src/main/res/layout/
  activity_main.xml
  content_main.xml
  fragment_first.xml
  fragment_second.xml
```

## Build
```sh
./gradlew assembleDebug
```

## Conventions
- View Binding is used (no `findViewById`)
- Fragment-based navigation via Navigation Component
- Standard Android project layout
