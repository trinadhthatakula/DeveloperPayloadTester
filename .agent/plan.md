# Project Plan

App Name: Developer Payload tester

**Common Issues (Cheat Sheet):**
* expecting_a_top_level_declaration : If you see `\n` in Kotlin files, it means literal escape characters were written. Use actual newline characters instead of writing escaped strings. For example, replace `\n` with `
` or use multi-line string literals when constructing file content. Always call `.replace("\\n", "\n")` before writing to disk.
* google_maps_api_key_missing_or_misconfigured : Apply this only if the project uses Google Maps. If Google Maps crashes or shows a blank screen, check that a valid API key is defined in the AndroidManifest.xml under the <meta-data android:name="com.google.android.geo.API_KEY"> tag. If missing, prompt the user for a key and write it into the manifest or local.properties as MAPS_API_KEY, depending on the project’s config pattern.
* room_database_not_reinitializing_on_emulator_persistent_data : When Room database changes (e.g., schema, default data) do not appear on the emulator despite version increments and `fallbackToDestructiveMigration()`, it's often due to persistent emulator data. Solution: For debug builds, programmatically delete the database before building it: `context.deleteDatabase("your_database_name")`. Ensure this is conditional on `BuildConfig.DEBUG` to prevent data loss in release builds. Example: `if (BuildConfig.DEBUG) { appContext.deleteDatabase("workout_database") }` in `DatabaseModule.kt`.
* unresolved_reference_buildconfig_in_android_project : If `BuildConfig` is not recognized during compilation, ensure `buildFeatures { buildConfig = true }` is present within the `android { ... }` block of your module's `build.gradle` file (e.g., `app/build.gradle.kts`). After adding/verifying, perform a Gradle sync (`File > Sync Project with Gradle Files`) and a clean build.
* load_api_key_from_local_properties : To securely load an API key from local.properties and expose it via BuildConfig in build.gradle.kts, add the snippet below (replace `API_KEY` with the correct name). Make sure the `import` and `localProps` code is placed at TOP LEVEL, outside any blocks.

```kotlin
// top of build.gradle.kts
import java.util.Properties

val localProps = Properties().also { props ->
    val f = rootProject.file("local.properties")
    if (f.exists()) f.inputStream().use { props.load(it) }
}

android {
    defaultConfig {
        val apiKey = localProps.getProperty("API_KEY")
            ?: error("API_KEY missing in local.properties. Add API_KEY=... to local.properties")
        buildConfigField("String", "API_KEY", "\"$apiKey\"")
    }
}
```

And ensure you have `API_KEY=your_key_here` inside `local.properties`.

* android_package_vs_project_path_confusion : Do not confuse the Android package name (e.g., com.example.app) with the project path (e.g., /path/to/project). Refer to the project root path to form absolute path necessary for file operations.
* gemini_model_name_selection_preference : Do not automatically default to 'gemini-1.5-flash'. Instead, perform a web search to identify the most current models and select the best fit for the task: flash models (Gemini 3 flash) for 95% of coding and tasks for speed/efficiency, pro models (Gemini 3 pro) for extreme reasoning, and specific image models (Gemini 2.5 flash image or Gemini 3 pro image) for visual generation requirements.
* api_key_loading_common_issues : <values accessible via `recall("api_key_loading_common_issues")` tool call>
* api_plan_limit_or_scope_mismatch_recovery : <values accessible via `recall("api_plan_limit_or_scope_mismatch_recovery")` tool call>Project Context: Developer Payload Tester
Project PackageName: com.spectra.developer.payload.tester
1. Core Mission
Build a hyper-fast, offline-first Android utility app for developers. The primary functions are JSON formatting/validation, JWT decoding, Base64 encoding/decoding, and Regex testing. The app must serve as a secure, local-only alternative to web-based formatters.
2. Strict Operating Conditions (Non-Negotiable)
* Zero Latency Time-to-Value: No splash screens, no onboarding flows, no artificial delays. The app must launch instantly into an actionable text input field.
* Air-Gapped Execution: Absolutely no network calls. Zero internet permissions in the manifest. All string parsing, decoding, and formatting must happen entirely on-device to guarantee payload security.
* Zero Intrusive Permissions: No storage, location, camera, or contact permissions. The app operates strictly on user-pasted clipboard data.
* No Analytics/Tracking: No Firebase Analytics, no Crashlytics. The user's privacy is absolute.
3. Technical Stack
* Language: Kotlin.
* UI Toolkit: Jetpack Compose (Material 3).
* Concurrency: Kotlin Coroutines.
* Dependency Injection: Koin.
* State Management: State-based UI using Kotlin Sealed Interfaces to represent Idle, Loading, Success, and Error states.
4. Architecture (Strict Clean Architecture + MVVM)
* Presentation Layer: Compose UI reacting strictly to state emitted by ViewModels. ViewModels handle user intents and communicate solely with the Domain layer.
* Domain Layer: Pure Kotlin. Contains highly specific Use Cases (e.g., FormatJsonUseCase, DecodeJwtUseCase) executing the business logic and heavy string manipulation off the main thread.
* Data Layer: Currently null (stateless MVP). The app does not persist data. If local history is authorized in the future, it will use Room or DataStore strictly on-device.
5. UI/UX Specifications
* Theme: Dark mode default. Developers use dark mode.
* Navigation: Minimalist bottom navigation or tab row to switch between the four core tools.
* Feedback: Instant, highly visible error states for invalid JSON or broken Regex syntax.

## Project Brief

# Project Brief: Developer Payload Tester

A high-performance, offline-first Android utility app designed for developers to safely format, validate, and manipulate common data payloads entirely on-device.


## Features
- **JSON Formatter & Validator:** Instantly prettify and validate JSON strings with syntax highlighting and clear error reporting.
- **JWT Decoder:** Decode JSON Web Tokens locally to inspect headers, payloads, and signatures without exposing sensitive data to the internet.
- **Base64 Encoder/Decoder:** Quickly convert strings to and from Base64 encoding for easy debugging.
- **Regex Tester:** Test and debug Regular Expressions with real-time feedback against sample input text.

## High-Level Technical Stack
- **Kotlin:** The primary language for robust and concise app logic.
- **Jetpack Compose (Material 3):** For a modern, declarative UI with a focus on dark mode and accessibility.
- **Kotlin Coroutines:** To handle heavy string manipulation and formatting tasks off the main thread, ensuring zero latency.
- **Koin:** A lightweight dependency injection framework to manage use cases and view models.
- **KSP (Kotlin Symbol Processing):** Used for efficient code generation (e.g., with Moshi for JSON parsing).

## UI Design Image
![UI Design](/Users/trinadhthatakula/AndroidStudioProjects/DeveloperPayloadtester/input_images/ui_mockup_payload_tester.jpg)
Image path = /Users/trinadhthatakula/AndroidStudioProjects/DeveloperPayloadtester/input_images/ui_mockup_payload_tester.jpg

## Implementation Steps

### Task_1_Foundation_and_Navigation: Set up the project architecture using Koin for DI, define common UI components (Sealed states for UI), and implement the main navigation structure (BottomBar/Tabs) to switch between the four tools. Add Koin dependencies to build files and ensure no internet permission is present in Manifest.
- **Status:** COMPLETED
- **Updates:** Successfully set up the foundation and navigation for the "Developer Payload Tester" app.
- **Acceptance Criteria:**
  - Koin dependencies added and initialized
  - Bottom navigation/Tabs functional with placeholder screens
  - Manifest has zero internet permissions
  - Project follows Clean Architecture structure
  - Build pass

### Task_2_JSON_and_JWT_Implementation: Implement the Domain layer UseCases for JSON formatting/validation and JWT decoding. Create the presentation layer (ViewModels and Compose UI) for these features based on the design mockup.
- **Status:** COMPLETED
- **Updates:** Successfully implemented the JSON Formatter and JWT Decoder features.
- **Acceptance Criteria:**
  - JSON formatter correctly prettifies/validates offline
  - JWT decoder extracts header/payload locally
  - The implemented UI must match the design provided in /Users/trinadhthatakula/AndroidStudioProjects/DeveloperPayloadtester/input_images/ui_mockup_payload_tester.jpg
  - App does not crash

### Task_3_Base64_and_Regex_Implementation: Implement UseCases for Base64 encoding/decoding and Regex testing. Develop the corresponding ViewModels and Compose screens based on the design mockup.
- **Status:** COMPLETED
- **Updates:** Successfully implemented the Base64 Converter and Regex Tester features.
- **Acceptance Criteria:**
  - Base64 operations work correctly offline
  - Regex tester provides real-time feedback for matches
  - The implemented UI must match the design provided in /Users/trinadhthatakula/AndroidStudioProjects/DeveloperPayloadtester/input_images/ui_mockup_payload_tester.jpg
  - App does not crash

### Task_4_UI_Polish_and_Verification: Refine the UI to ensure Material 3 compliance, Dark Mode as default, and Edge-to-Edge display. Create an adaptive app icon. Run and verify the entire application.
- **Status:** COMPLETED
- **Updates:** The "Developer Payload Tester" app has been successfully developed, polished, and verified.

Key accomplishments:
- Implemented JSON Formatter, JWT Decoder, Base64 Converter, and Regex Tester as per requirements.
- Followed a strict Clean Architecture with Koin DI and Jetpack Compose UI.
- Adhered to a Dark Mode default "Cyan & Charcoal" Material 3 theme.
- Implemented full Edge-to-Edge display and handled window insets correctly.
- Created an adaptive app icon matching the "Payload Tester" brand.
- Verified zero internet permissions and offline-only data processing.
- Confirmed stability and feature completeness with the critic_agent.
- The critic_agent confirmed the app is stable, functionally complete, and 95% similar to the design mockup.
- The critic_agent suggested removing redundant dependencies (Retrofit, OkHttp, etc.) which were likely part of a default template but not used.

The app is now complete and ready for use.
- **Acceptance Criteria:**
  - Dark mode is set as default
  - Edge-to-edge display implemented
  - Adaptive app icon created
  - The implemented UI must match the design provided in /Users/trinadhthatakula/AndroidStudioProjects/DeveloperPayloadtester/input_images/ui_mockup_payload_tester.jpg
  - All existing tests pass
  - Build pass
  - App does not crash
  - Critic_agent confirms application stability and alignment with requirements
- **Duration:** N/A

