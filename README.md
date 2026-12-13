# Java Selenium and Appium framework

Maven framework with a shared test, screen, flow, data, and support layout. `DriverFactory` creates Android and iOS native Appium sessions, and can also create Selenium browser sessions with `platform=web`.

## Requirements

- JDK 17+
- Maven 3.9+
- Appium 2 server and the relevant driver (`uiautomator2` for Android, `xcuitest` for iOS)
- An Android emulator/device, or an iOS simulator/device on macOS

Install Appium drivers with `appium driver install uiautomator2` or `appium driver install xcuitest`, then start the server with `appium`.

## Configure and run

Edit `src/test/resources/config/framework.properties` or override settings from the command line. Android and iOS require an app build path (`.apk`/`.aab` or `.app`/`.ipa`) or an installed app identifier (`android.appPackage` and `android.appActivity`, or `ios.bundleId`).

```sh
mvn test -Dplatform=android -Dapp.path=/absolute/path/to/app.apk -Dandroid.deviceName="Pixel_8_API_35"
mvn test -Dplatform=ios -Dapp.path=/absolute/path/to/MyApp.app -Dios.deviceName="iPhone 16"
```

For an already installed app, omit `app.path` and set the platform-specific package/activity or bundle ID. Point `appium.serverUrl` at a remote Appium server when needed.

Configuration precedence is JVM system property, environment variable, then properties file. For example, `-Dios.udid=...` or `ANDROID_DEVICE_NAME=...`.

## Project layout

```text
src/test/java/com/example/mobile/
├── tests/       # Test scenarios
├── screens/     # Screen objects and locators
├── flows/       # Reusable user journeys
├── data/        # Test data helpers
└── support/     # DriverFactory, TestHooks, Waits, Config
src/test/resources/
├── config/      # Environment and device configuration
└── testdata/    # Test data files
```

The sample screen uses placeholder accessibility IDs (`welcome_heading`, `continue_button`); replace them with IDs from your app. Keep native locators accessible across platforms where practical, or branch the locator in the screen object based on the configured platform. A real app and device are needed to execute the sample journey.

## Mobile utilities

Reusable helpers live in `com.example.mobile.utils`:

- `ElementUtils`: wait-backed tap, type, replace text, text/attribute lookup, presence checks, and conditional tap.
- `GestureUtils`: cross-platform W3C touch tap, long press, directional swipe, and bounded scroll-to-element. Create it from an `AppiumDriver`.
- `KeyboardUtils`: hide the soft keyboard without failing if it is already hidden.
- `AlertUtils`: wait for and inspect/accept/dismiss native or browser alerts.
- `AppUtils`: background, activate, terminate, restart (preserving app data), and rotate the app/session.
- `DeviceUtils`: platform/device name, screen dimensions, and orientation.
- `ScreenshotUtils`: save timestamped PNG screenshots under `screenshots/`.
- `TestDataUtils`: load `.properties` files from `src/test/resources/testdata`.

`Waits` also exposes explicit waits for presence, visibility, clickability, enabled/selected state, text, disappearance, or a custom Selenium condition. These helpers intentionally accept a driver/session rather than relying on global state, so they can be shared safely by parallel tests.
# AppiumFramework-Android_IOS
# AppiumFramework-Android_IOS
