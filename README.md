# FinPlus (IDBI Bank)

FinPlus is a modern financial technology application developed for IDBI Bank, designed to empower users with comprehensive insights into their financial health, transactions, and savings goals. This project is built using **Kotlin Multiplatform (KMP)** and **Compose Multiplatform (CMP)** to deliver a seamless, native-like experience across both Android and iOS platforms.

## Architecture Highlights
- **Clean Architecture**: Strictly separates the domain, data, and presentation layers for scalable and maintainable code.
- **SOLID Principles**: Enforces best practices with well-defined UseCases, Repositories, and Mappers.
- **MVI (Model-View-Intent)**: Ensures a predictable state-driven UI flow through robust generic Redux Stores.
- **Networking**: Leverages `Ktor` with a unified `safeApiCall` wrapper for resilient API consumption and error handling (targeting the sandbox environment: `www.sandboxidbi.com`).
- **Dependency Injection**: Utilizes `Koin` for lightweight, cross-platform DI.

## Project Structure
* [/androidApp](./androidApp) contains the Android application entry point. This includes the Activity and UI rendering for Android.
* [/iosApp](./iosApp/iosApp) contains the iOS application entry point. This is where you should add SwiftUI code and bind the KMP frameworks.
* [/sharedLogic](./sharedLogic/src) is for the core business logic shared between app targets.
  The most important subfolder is [commonMain](./sharedLogic/src/commonMain/kotlin), which contains the Domain models, UseCases, Repositories, and Network layer.
* [/sharedUI](./sharedUI/src) is for code that is shared across Compose Multiplatform applications (if applicable).

## Running the apps
Use the run configurations provided by the run widget in your IDE's toolbar. You can also use these commands and options:

- **Android app**: `./gradlew :androidApp:assembleDebug`
- **iOS app**: open the [/iosApp](./iosApp) directory in Xcode and run it from there.

## Running tests
Use the run button in your IDE's editor gutter, or run tests using Gradle tasks:

- **Android tests**: `./gradlew :sharedUI:testAndroidHostTest :sharedLogic:testAndroidHostTest`
- **iOS tests**: `./gradlew :sharedLogic:iosSimulatorArm64Test`

---
*Built for IDBI Bank.* Learn more about [Kotlin Multiplatform](https://www.jetbrains.com/help/kotlin-multiplatform-dev/get-started.html)…