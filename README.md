This is a Kotlin Multiplatform project generated with the
[Kotlin Multiplatform Wizard](https://kmp.jetbrains.com/). It targets **Android**
as the active platform; the Desktop (JVM) module is kept buildable but is parked
until `PROJECT.md` unlocks it. iOS is not part of this project.

* [/shared](./shared/src) contains the shared Compose Multiplatform UI and logic:
  - [commonMain](./shared/src/commonMain/kotlin) is shared across all targets
    (~90% of the code: UI, ViewModels, DB, rules engine).
  - [androidMain](./shared/src/androidMain/kotlin) is Android-specific code.
  - [jvmMain](./shared/src/jvmMain/kotlin) is Desktop-specific code.
* [/androidApp](./androidApp) is the Android entry point (`MainActivity`).
* [/desktopApp](./desktopApp) is the Desktop entry point (parked).

### Running the apps

- Android app: `./gradlew :androidApp:assembleDebug`
  Then install the debug APK on a device/emulator.
- Desktop app (parked, but buildable):
  - Standard run: `./gradlew :desktopApp:run`
  - Hot reload: `./gradlew :desktopApp:hotRun --auto`

### Running tests

- Android host tests: `./gradlew :shared:testAndroidHostTest`
- Desktop tests: `./gradlew :shared:jvmTest`

---

Learn more about [Kotlin Multiplatform](https://www.jetbrains.com/help/kotlin-multiplatform-dev/get-started.html)…
