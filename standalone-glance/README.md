# Lawnchair Glance

An experimental standalone Android app based on the Smartspace/At a Glance work in Lawnchair.

## Goals

- Run independently of Lawnchair Launcher.
- Keep Smartspacer integration out of the app.
- Rebuild data sources against Android APIs instead of depending on Launcher internals.
- Start with a small, buildable Android application shell.

## Current status

The initial application scaffold is in place. The current screen is a placeholder. No Smartspace UI, data providers, widget, or Smartspacer SDK has been ported into this app yet.

## Build

From the repository root, using the repository Gradle wrapper:

```bash
./gradlew -p standalone-glance :app:assembleDebug
```

Requirements: JDK 17 and Android SDK Platform 36.

## Planned modules

- UI: cards, typography, layout, transitions.
- Data: calendar, weather, battery, media, date/time.
- Settings: source toggles, permissions, formatting.
