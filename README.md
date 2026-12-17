
# WeatherWise AI 🌤️

**Plan smarter. Let the weather guide your decisions.**

WeatherWise AI is a native Android application designed to help people plan activities, events, and travel using meteorological data and AI-powered contextual recommendations.

Instead of simply displaying weather forecasts, the application aims to transform reliable weather information into practical guidance.

> **Project Status:** Early development. The Android foundation, Design System v1.0, code quality tooling, and CI pipeline are implemented. The initial Home screen and type-safe main navigation were merged into `main` through [PR #6](https://github.com/rudrigaum/WeatherWiseAI-Android/pull/6). Weather data remains demonstrative. Real meteorological data and AI integration are not implemented yet.

## Overview

WeatherWise AI aims to answer questions such as:

- "What's the best time to go running this weekend?"
- "Will it be too hot for a football match tomorrow?"
- "Should I bring a jacket to a concert next month?"
- "Is tomorrow a good day to visit the beach?"

The application aims to interpret user intentions, identify relevant dates and locations, retrieve appropriate meteorological information, and provide recommendations grounded in validated data.

The project demonstrates native Android development, software architecture, accessibility, automated testing, and the responsible integration of AI.

## Current Implementation

### Android Foundation

- Kotlin and Jetpack Compose with Material 3.
- Minimum Android version: API 26 (Android 8.0).
- Design System v1.0 with semantic colors, typography, spacing, shapes, and reusable components.
- Light Mode and Dark Mode support.
- Gradle Kotlin DSL and Version Catalog.
- ktlint and Android Lint.
- GitHub Actions for formatting, lint, build, and unit tests.
- JUnit 4 and AndroidX Compose UI Testing infrastructure.

### Home Screen

The initial Home implementation includes:

- Weather overview with demonstrative values.
- Hourly weather presentation.
- Daily activity suggestion.
- City selection and device location actions with informational feedback.
- Primary "Plan with AI" action.
- Main navigation for Home, Planner, and Forecast.
- Placeholder content for unfinished destinations.
- Instrumented tests covering the main navigation flows.

**Important:** All current weather values are illustrative and must not be interpreted as live observations or forecasts.

The application explicitly identifies demonstration data.

Manual city selection and device location access are not implemented yet. Their current actions do not request location permissions.

### Navigation

Navigation uses Jetpack Navigation Compose with Kotlin Serialization and type-safe destinations.

The application defines four destinations:

- `AppDestination.Home`
- `AppDestination.Planner`
- `AppDestination.Forecast`
- `AppDestination.AiAnalysis`

The bottom navigation contains three tabs: Home, Planner, and Forecast.

AI Analysis is intended to be accessed through the Planner flow, rather than through a separate bottom navigation tab.

The Home planning action currently navigates to the Planner placeholder.

## Planned MVP

### Home

Display current weather conditions, hourly forecasts, contextual suggestions, and location controls using real meteorological data.

### AI Planner

- Accept free-form natural language questions.
- Provide optional activity suggestions.
- Interpret dates, locations, and user intentions.
- Request clarification when essential information is missing.
- Prioritize explicitly provided locations and dates over device location.

### AI Analysis

- Present contextual recommendations grounded in validated weather data.
- Render structured results through native components.
- Explain relevant weather conditions and uncertainty.
- Attribute meteorological information to its sources.
- Handle unavailable or incomplete information transparently.

### Forecast

- Display detailed hourly and daily forecasts.
- Present relevant meteorological indicators.
- Use clearly labeled historical information when appropriate.
- Distinguish historical observations from future forecasts.

## Technology Stack

| Category | Technology | Status |
|---|---|---|
| Language | Kotlin 2.2.10 | Configured |
| User Interface | Jetpack Compose + Material 3 | Implemented |
| IDE | Android Studio 2026.2.2 Patch 1 | Development environment |
| Gradle | 9.6.0 | Configured |
| Android Gradle Plugin | 9.5.2 | Configured |
| Compose BOM | 2026.02.01 | Configured |
| Gradle JVM | Java 25 | Configured |
| Java Source/Target | Java 17 | Configured |
| Minimum Android Version | API 26 | Configured |
| Compile SDK | API 37 | Configured |
| Target SDK | API 37 | Configured |
| Design System | Compose + MaterialTheme | Implemented |
| Architecture | Clean Architecture + MVVM | Incremental adoption |
| State Management | StateFlow + UDF | Planned for stateful features |
| Navigation | Navigation Compose 2.10.2 | Implemented |
| Route Serialization | Kotlin Serialization | Implemented |
| Dependency Injection | Hilt + constructor injection | Planned |
| Weather Provider | Open-Meteo | Planned |
| AI Integration | Secure backend / API gateway | Planned |
| Networking | Retrofit/OkHttp or Ktor | Under evaluation |
| Local Persistence | Room, if required | Under evaluation |
| Unit Testing | JUnit 4 | Configured |
| UI Testing | Compose UI Test + AndroidX Test | Navigation tests implemented |
| Code Quality | Android Lint | Configured |
| Formatting | ktlint | Configured |
| CI | GitHub Actions | Implemented |
| Static Analysis | SonarQube Cloud | Under evaluation |

The project prioritizes native Android components and avoids unnecessary external dependencies.

## Architecture

WeatherWise AI follows an incremental **Clean Architecture + MVVM** approach with Unidirectional Data Flow (UDF).

The architecture separates responsibilities into Domain, Data, and Presentation as real requirements are implemented.

### Domain

Planned responsibilities:

- Business entities and rules.
- Meaningful use cases.
- Repository contracts where dependency inversion is needed.
- Domain-specific error handling.
- Deterministic weather validation and interpretation rules.

### Data

Planned responsibilities:

- API clients and data sources.
- Network DTOs and serialization.
- Explicit DTO-to-domain mapping.
- Repository implementations.
- Translation of infrastructure errors.

### Presentation

Current and planned responsibilities:

- Jetpack Compose screens.
- Reusable Design System components.
- Presentation models and UI state.
- Navigation callbacks and user interactions.
- ViewModels exposing immutable `StateFlow<UiState>` when stateful features are introduced.
- Lifecycle-aware state collection.

### Current Architecture

The project currently uses a single Gradle module: `:app`.

The implemented UI foundation includes:

- `MainActivity` as the application entry point and navigation integration.
- `AppNavHost` for destination registration.
- `AppBottomBar` for bottom navigation.
- `AppDestination` for type-safe destinations.
- `HomeScreen` as a stateless Composable.
- `HomeUiModel` and `HourlyForecastUiModel` as presentation models.
- `HomeDemoData` as an isolated demonstration fixture.

The current implementation does not yet require a weather repository, network data source, or Home ViewModel.

Domain and Data components will be introduced when real weather integration and business rules require them.

Dependencies should be injected explicitly, with Hilt introduced when appropriate.

The architecture prioritizes testability and clear responsibility boundaries over premature abstraction.

## Weather Data and AI

Open-Meteo is the planned initial provider for weather forecasts and historical meteorological information.

The application must distinguish between:

- Forecast data within the provider's supported forecast horizon.
- Historical meteorological information.
- Missing or unavailable weather data.

Some supported forecast configurations extend up to 16 days, depending on the endpoint and model.

Historical information must never be represented as an exact forecast for a future event.

### Planned AI Analysis Flow

1. Interpret the user's question.
2. Identify relevant dates, locations, and activities.
3. Retrieve appropriate meteorological information.
4. Validate weather facts and deterministic business rules.
5. Generate contextual explanations using validated data.
6. Display structured results with source attribution.

AI-generated responses must not invent temperatures, precipitation probabilities, event schedules, or data sources.

The MVP does not independently verify whether a referenced sporting event, concert, or other activity is scheduled.

AI integration will use a backend or API gateway. Private provider credentials must not be embedded in the Android application.

The backend implementation, AI provider, request limits, and budget remain to be defined.

## Privacy and Security

Privacy is a core architectural requirement.

- Device location access will be optional.
- Approximate location will be preferred when sufficient.
- Users will be able to select a city manually.
- Location permissions will be requested only when relevant.
- Background location tracking is outside the MVP scope.
- Explicit locations in user questions will take precedence over device location.
- Only necessary contextual information should be transmitted to external services.
- Private backend and AI credentials must not be embedded in the APK.
- Backend responses must be validated before use.
- Network errors, timeouts, cancellation, and malformed responses must be handled.

## Accessibility and Localization

The application prioritizes:

- TalkBack-compatible semantics.
- Accessible labels and navigation.
- Scalable typography.
- Sufficient contrast.
- Accessible touch targets.
- Light Mode and Dark Mode support.
- Brazilian Portuguese interface content.
- Meaningful loading, empty, and error states.

Accessibility must be considered during implementation and validated as the feature set evolves.

## Getting Started

### Requirements

- Android Studio with Jetpack Compose support.
- Android SDK API 37.
- A compatible JDK.
- Android emulator or physical device running Android 8.0 or later.
- Git.

The project uses the Gradle Wrapper.

The development baseline uses Java 25 for the Gradle runtime and Java 17 source/target compatibility.

### Clone

```bash
git clone https://github.com/rudrigaum/WeatherWiseAI-Android.git
cd WeatherWiseAI-Android
```

### Open and Run

1. Open the repository in Android Studio.
2. Allow Gradle synchronization to complete.
3. Select a compatible emulator or physical device.
4. Run the `app` configuration.

The current Home screen displays demonstrative weather values.

Live forecasts and AI recommendations are not yet available.

### Command-Line Build

```bash
./gradlew :app:assembleDebug
```

## Code Quality

### ktlint

```bash
./gradlew :app:ktlintCheck
```

### Android Lint

```bash
./gradlew :app:lintDebug
```

### Git Whitespace Validation

```bash
git diff --check
```

The repository uses `.editorconfig` for editor conventions and `.gitattributes` for Git file handling.

## Testing

### Unit Tests

```bash
./gradlew :app:testDebugUnitTest
```

### Instrumented Tests

Start a compatible Android emulator or connect a physical device.

Confirm that Android Debug Bridge recognizes the device:

```bash
adb devices -l
```

Run:

```bash
./gradlew :app:connectedDebugAndroidTest
```

Instrumented navigation tests are implemented in `MainNavigationTest`.

The test scenarios include:

- Switching between Home, Planner, and Forecast.
- Navigating from the Home planning action to Planner.
- Returning from Planner to Home through system Back navigation.

These tests use Compose UI Testing, AndroidX Test, and Espresso.

Instrumented tests require a running device and are not part of the default GitHub Actions workflow.

### Testing Strategy

Future automated tests will prioritize:

- Domain rules and use cases.
- Weather DTO mapping and validation.
- ViewModel state transitions.
- Coroutines and Flow behavior.
- Location permission handling.
- Date and location interpretation.
- Network failures and recovery.
- AI response validation.
- Accessibility semantics.

Controlled dependencies, fixtures, fakes, and test dispatchers should be introduced where appropriate.

Equivalent backend contract fixtures may be shared across Android and iOS without sharing native application code.

## Continuous Integration

GitHub Actions validates pull requests targeting `main` and pushes to `main`.

The Android CI workflow performs:

- Kotlin formatting verification.
- Android Lint.
- Debug APK build.
- Unit tests.

Instrumented tests are executed separately on a connected Android device or emulator.

## Roadmap

### Foundation

- [x] Create the native Android project.
- [x] Configure Kotlin and Jetpack Compose.
- [x] Configure Gradle and Version Catalog.
- [x] Configure Android SDK compatibility.
- [x] Initialize the Git repository.
- [x] Configure `.gitignore`.
- [x] Configure ktlint.
- [x] Configure GitHub Actions.
- [x] Implement Design System v1.0.
- [ ] Complete repository governance.
- [ ] Evaluate SonarQube Cloud integration.

### Application

- [x] Implement the initial Home interface.
- [x] Implement type-safe main navigation.
- [x] Implement bottom navigation for three tabs.
- [x] Add instrumented navigation tests.
- [ ] Integrate Open-Meteo forecasts.
- [ ] Implement manual city selection.
- [ ] Implement optional approximate device location.
- [ ] Implement the AI Planner.
- [ ] Integrate the secure AI backend.
- [ ] Implement the AI Analysis screen.
- [ ] Implement detailed forecasts and historical weather views.
- [ ] Expand automated test coverage.
- [ ] Validate accessibility across critical flows.
- [ ] Improve error handling, cancellation, and recovery behavior.

## Cross-Platform Vision

WeatherWise AI is being developed as two independent native applications:

- **Android:** Kotlin and Jetpack Compose.
- **iOS:** Swift and SwiftUI.

Both applications share product goals, functional requirements, and planned backend contracts while preserving their platform-native architectures and UI implementations.

The iOS application is maintained separately in the [WeatherWiseAI-iOS repository](https://github.com/rudrigaum/WeatherWiseAI-iOS).

**This repository contains only the Android application.**

## Project Principles

- Clean Architecture and separation of concerns.
- SOLID, DRY, and KISS where appropriate.
- Unidirectional Data Flow.
- Explicit dependency injection.
- Testable business logic.
- Accessibility by design.
- Privacy and security by design.
- Structured concurrency and lifecycle awareness.
- Incremental development.
- Conventional Commits and Pull Request reviews.
- Documentation of architectural decisions and trade-offs.

## License

A software license has not yet been selected.

The repository is publicly accessible, but no additional reuse or redistribution permissions are granted until a license is explicitly provided.
