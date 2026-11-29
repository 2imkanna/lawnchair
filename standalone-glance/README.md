# Lawnchair Glance

An experimental standalone Android app inspired by Lawnchair's Smartspace / At a Glance implementation.

## Goals

- Run independently of Lawnchair Launcher.
- Keep Smartspacer integration out of this app.
- Rebuild data sources against Android APIs instead of depending on Launcher internals.
- Keep the first release lightweight and permission-conscious.

## Current status

- Standalone Android application shell.
- Live local date and time, formatted using the device locale and 12/24-hour preference.
- Battery percentage and charging state from Android's sticky battery broadcast.
- Screen refreshes while visible when time, date, timezone, or battery state changes.
- No home-screen widget, launcher dependency, root access, Accessibility Service, or Smartspacer SDK.

The app currently uses native Android Views. Smartspace cards and the original Lawnchair model classes have not yet been ported.

## Build

From the repository root:

```bash
./gradlew -p standalone-glance :app:assembleDebug
```

Requirements: JDK 21 and Android SDK Platform 36.

## Planned work

1. Port the reusable Smartspace card presentation and model concepts.
2. Add calendar events with an explicit runtime permission flow.
3. Add media session information.
4. Add optional weather provider support.
5. Add per-card settings and visual customization.
