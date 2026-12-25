# TUI Challenge - Mobile Test Automation

Appium, Java, Cucumber BDD, TestNG and Maven with Page Object Model.

## Prerequisites

- JDK 17 or newer, with JAVA_HOME set
- Maven 3.9+
- Android Studio with SDK, platform-tools and an emulator; ANDROID_HOME set
- Node.js LTS
- Appium and the Android driver:

```
npm install -g appium
appium driver install uiautomator2
appium driver doctor uiautomator2
```

## Run

1. Clone the repository. The APK must be at `app/TUIChallengeApp.apk`.
2. Start an Android emulator and check it with `adb devices`.
3. Start the server in one terminal: `appium`
4. In the project folder, run: `mvn clean test`

Run by tag: `mvn clean test -Dcucumber.filter.tags="@smoke"`

## Results

- Cucumber HTML report: `target/cucumber-reports/report.html` (includes screenshots)
- TestNG results: `target/surefire-reports`

## Configuration

Settings are in `src/test/resources/config.properties` and can be overridden with `-Dkey=value`. Test data and expected results are in `src/test/resources/testdata.json`.

## Scope and limitations

- Android only (an APK was provided).
- Tested locally on an emulator. Not run on a device cloud.
- CI workflow: `.github/workflows/tests.yml`.
**NOTE**
  Cloud execution is not yet supported or tested.
