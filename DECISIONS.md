# Decisions

## Project structure
Page Object Model: locators and actions live in page classes, assertions in step definitions, device setup in DriverManager, and settings and data in resource files. A new app needs new pages, features and data, while the driver, retry and configuration code is reused. The driver is held in a ThreadLocal.

## AI usage
I used Claude (AI) to generate the framework code, CI workflow and documentation drafts, and to guide the environment setup.
Corrections needed:
- The generated TestRunner used an old `scenarios()` signature and failed to compile. It was changed to `scenarios(ITestContext)`.
- Appium session creation timed out on my slow emulator, so server install and adb timeouts were increased.

## Why these 5 scenarios
They follow the user journeys that decide whether a release is usable: logging in and seeing results, filtering by tab, reading a listing's details, being blocked when mandatory fields are missing, and password security. Each scenario combines several manual checks of one journey, so one early failure does not hide unrelated areas. Tab checks cover the first listings, not the whole list.

## Observations to report (not automated)
- The date picker leaves future dates enabled. Whether the form accepts one still needs checking.
- The price button is disabled.
- Riu Madeira shows rating 5 but the icons show about 4.5.
- Board type and destination text appear in German while the rest of the app is in English.

**Corrections needed**
- The password visibility check timed out in the test run. It was changed to verify the field text and the Show/Hide password icon.
- The app accepts a future date of birth and allows login.

## With more time
Date boundary checks, full-list scrolling checks, invalid input cases, cloud execution, and richer logging.

## CI and parallel execution across iOS and Android
Use a CI matrix with one job per platform: Android on a Linux runner with an emulator, iOS on a macOS runner with a simulator and the XCUITest driver (needs an iOS build of the app). Select capabilities by a platform property. For parallel runs on one machine, give each thread its own device, systemPort (Android) or wdaLocalPort (iOS), and raise data-provider-thread-count.
