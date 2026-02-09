# AGENTS.md
# Guidance for agentic coding in this repository
# Scope: Android Kotlin app (PokeApp)

## Repository Snapshot
- Project type: Android app (single module `:app`)
- Language: Kotlin (JVM target 11)
- Build system: Gradle (Kotlin DSL)
- UI: ViewBinding + RecyclerView
- Networking: Retrofit + Gson
- Images: Picasso
- Concurrency: Kotlin coroutines

## Commands (Build / Lint / Test)
Run commands from repo root.

### Build
- Debug APK: `./gradlew assembleDebug`
- Release APK: `./gradlew assembleRelease`

### Lint
- Android lint (all variants): `./gradlew lint`
- Android lint (debug): `./gradlew lintDebug`

### Unit Tests (JVM)
- All unit tests: `./gradlew test`
- Debug unit tests only: `./gradlew testDebugUnitTest`
- Single unit test class:
  `./gradlew testDebugUnitTest --tests "com.diego.pokeapp.ExampleUnitTest"`
- Single unit test method:
  `./gradlew testDebugUnitTest --tests "com.diego.pokeapp.ExampleUnitTest.addition_isCorrect"`

### Instrumented Tests (Device / Emulator)
- All instrumented tests (debug): `./gradlew connectedDebugAndroidTest`
- Single instrumented test class:
  `./gradlew connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=com.diego.pokeapp.ExampleInstrumentedTest`
- Single instrumented test method:
  `./gradlew connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=com.diego.pokeapp.ExampleInstrumentedTest#useAppContext`

### Clean
- Clean build outputs: `./gradlew clean`

## Code Style Guidelines
Follow Kotlin official style (`kotlin.code.style=official`).

### Formatting
- Indent with 4 spaces.
- One top-level class per file unless tightly related data classes.
- Keep lines concise; wrap long call chains on new lines.
- Use trailing commas only if already established in the file.
- Avoid adding comments unless the logic is non-obvious.

### Imports
- Prefer explicit imports over wildcard imports.
- Group imports by Android / third-party / project only if needed for clarity.
- Keep unused imports removed.

### Naming
- Packages: lowercase (e.g., `com.diego.pokeapp`).
- Classes / interfaces / data classes: PascalCase.
- Functions / variables: camelCase.
- Constants: UPPER_SNAKE_CASE (use `const val`).
- Use clear, domain-relevant names (Pokemon, Type, Sprite).

### Types and Nullability
- Prefer non-null types whenever possible.
- If a value can be absent, model it with nullable types and handle it explicitly.
- Use data classes for API DTOs (see `PokemonData.kt`).

### Error Handling
- For Retrofit calls, check `isSuccessful` and handle `body() == null`.
- Surface user-facing errors via UI (e.g., Toast) only on the main thread.
- Avoid swallowing exceptions silently; log or show a user-visible message when appropriate.

### Concurrency
- Network calls must run off the main thread (use `Dispatchers.IO`).
- UI updates must run on the main thread (use `runOnUiThread` or `Dispatchers.Main`).
- Keep coroutine scope lifetime aligned with the UI lifecycle; avoid leaking activities.

### Android / UI
- Prefer ViewBinding for view access.
- RecyclerView adapters should be small and focused on binding.
- Use `notifyDataSetChanged()` only when a diffing strategy is not in place.
- Keep Activity logic readable; extract helpers when methods grow large.

### API Layer
- Retrofit service interfaces live in `PokeApiService.kt`.
- Keep base URL in a single place (currently in `MainActivity.getRetrofit()`).
- If adding endpoints, model responses with data classes and `@SerializedName`.

### Logging and Debugging
- Use `Log` for developer diagnostics; avoid logging sensitive data.
- Prefer clear, short tags (e.g., `MainActivity`).
- Remove temporary logs when finishing a feature unless they add long-term value.
- For user-visible failures, prefer Toast or UI state over logs alone.

### Resources and Layouts
- Keep layout IDs descriptive and consistent with existing XML (e.g., `tvPokemonName`).
- Use ViewBinding rather than `findViewById`.
- Prefer string resources for user-facing text unless already hardcoded nearby.
- Reuse colors/dimens where possible; avoid inline magic numbers in layouts.
- Keep RecyclerView item layouts focused on a single responsibility.

### Dependency and Gradle Updates
- Avoid adding new dependencies unless required by the task.
- Keep dependency versions centralized if a version catalog is introduced later.
- Do not edit `local.properties` or commit local paths.

### Tests
- Unit tests go in `app/src/test/...`.
- Instrumented tests go in `app/src/androidTest/...`.
- Name tests for behavior (e.g., `returnsPokemon_whenNameValid`).

## Project Conventions Observed
- Comments in source files are in Spanish; preserve the existing language in nearby comments.
- The app uses Retrofit + Gson; keep JSON field mapping in DTOs.
- UI is updated after data fetch completes (single UI update per search).

## Files and Locations
- App code: `app/src/main/java/com/diego/pokeapp/`
- Unit tests: `app/src/test/java/com/diego/pokeapp/`
- Instrumented tests: `app/src/androidTest/java/com/diego/pokeapp/`
- Gradle config: `build.gradle.kts`, `app/build.gradle.kts`, `settings.gradle.kts`

## Dependency Notes
- Kotlin coroutines: `org.jetbrains.kotlinx:kotlinx-coroutines-android`
- Retrofit: `com.squareup.retrofit2:retrofit` + `converter-gson`
- Images: `com.squareup.picasso:picasso`

## Cursor/Copilot Rules
- No `.cursor/rules/`, `.cursorrules`, or `.github/copilot-instructions.md` found in this repo.

## Agent Behavior Guidelines
- Keep changes minimal and consistent with existing patterns.
- Avoid reformatting unrelated code.
- Do not introduce new build tools or linters without a clear request.
- Do not edit `local.properties` or add secrets.
- When adding new files, place them under the correct source set.

## Quick Checklist Before Submitting Changes
- Code compiles for `assembleDebug`.
- Unit tests pass if you touched logic.
- UI updates happen on the main thread.
- Imports are clean and explicit.
- Naming matches existing conventions.
