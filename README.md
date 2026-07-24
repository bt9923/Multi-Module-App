# Multi-Module App

A modern Android sample built as a **multi-module** project. It shows a branded splash
screen, then a list of football matches fetched from a remote API and rendered with
Jetpack Compose.

---

## Tech Stack

| Area | Technology |
|------|-----------|
| Language | **Kotlin** (2.2.x) |
| UI | **Jetpack Compose** + **Material 3** |
| Navigation | **Navigation Compose** — type-safe routes via **kotlinx.serialization** |
| Dependency Injection | **Hilt** (Dagger) with **KSP** |
| Networking | **Retrofit** + **OkHttp** (logging interceptor) |
| JSON | **kotlinx.serialization** (Retrofit converter) |
| Async | **Kotlin Coroutines** + **Flow / StateFlow** |
| Image loading | **Coil 3** (OkHttp network) |
| Splash | **AndroidX Core SplashScreen** API |
| Build | **Gradle Kotlin DSL** + **Version Catalog** (`libs.versions.toml`), AGP 9 (built-in Kotlin) |

---

## Architecture

The app follows **MVVM** with a **Clean Architecture**-style layering (data / domain / ui)
inside the feature module, and a **multi-module** structure for separation and reuse.

### Modules

```
:app              → Application entry point. Hosts the single Activity (MainActivity)
                    and the app-wide NavHost. Wires all feature modules together.
                    Contains @HiltAndroidApp Application + SplashScreen setup.

:splash           → Splash feature. Shows the app icon for a short delay, then emits a
                    navigation target. Depends only on :core_navigation.

:jetsnack         → Home feature (namespace com.example.home). Fetches & displays matches.
                    Full data/domain/ui layering lives here.

:core_navigation  → Shared, type-safe navigation routes (FeatureGraph). The "bridge"
                    that lets feature modules navigate without depending on each other.
```

Dependency direction (only `:app` knows every module):

```
        :app
       /  |  \
:splash :jetsnack  ──┐
       \  |          │
     :core_navigation◄┘
```

### Layers (inside `:jetsnack` → `com.example.home`)

```
ui/                 Presentation (Compose + MVVM)
├── MatchScreen.kt        @Composable screen, observes UiState, renders the list
├── ResultCard.kt         Match card UI
├── viewmodel/
│   └── MatchViewModel.kt  @HiltViewModel, exposes StateFlow<MatchUiState>
├── state/
│   └── MatchUiState.kt    sealed interface: Loading / Success / Error
└── theme/                 Compose theme

domain/             Business logic (framework-agnostic)
├── model/Match.kt         Domain models (Match, Team)
├── repository/MatchRepository.kt   Repository abstraction (interface)
└── usecase/GetMatchUseCase.kt      Single-responsibility use case

data/               Data sources & implementation
├── remote/SportScoreApi.kt          Retrofit service
├── remote/dto/MatchesResponseDto.kt DTOs (@Serializable)
├── mapper/MatchMapper.kt            DTO → domain mapping
└── repository/MatchRepositoryImpl.kt  Repository implementation (runs on IO dispatcher)

di/                 Hilt modules
├── NetworkModule.kt        Provides Json, OkHttpClient, Retrofit, SportScoreApi, IO dispatcher
└── RepositoryModule.kt     Binds MatchRepository → MatchRepositoryImpl

nav/
└── HomeNavigation.kt       Exposes homeGraph(navController) to :app
```

### Data flow

```
MatchScreen ──observes──► MatchViewModel ──► GetMatchUseCase ──► MatchRepository
   ▲                          (StateFlow)                            │
   │                                                                 ▼
   └──────────── MatchUiState (Loading/Success/Error) ◄── MatchRepositoryImpl
                                                              │  (Retrofit + OkHttp)
                                                              ▼
                                                       SportScoreApi  ──►  DTO ──► Match
```

1. `MatchScreen` collects `MatchViewModel.uiState` and triggers `loadMatches()`.
2. The ViewModel calls `GetMatchUseCase`, which delegates to `MatchRepository`.
3. `MatchRepositoryImpl` calls `SportScoreApi` (Retrofit) on the IO dispatcher, maps the
   DTO to the domain `Match`, and returns a `Result`.
4. The result is emitted as `MatchUiState` and rendered as a list of `ResultCard`s.

---

## API

```
GET https://sportscore.com/api/widget/matches/?sport=football&limit=20
```

Response is deserialized by `MatchesResponseDto` and mapped to the domain `Match` model.

---

## App Flow

```
Cold start
   └─► OS system splash (blank, blends in via Core SplashScreen API)
        └─► Splash composable (app icon + short delay)
             └─► MatchScreen (football matches)
```

---

## Project Setup

- **Min SDK:** 24
- **Compile SDK:** 36
- **JDK:** 11
- Dependencies are centralized in `gradle/libs.versions.toml` (version catalog).

### Build

```bash
./gradlew :app:assembleDebug
```

### Notable build configuration

This project uses **AGP 9 with built-in Kotlin support** (modules don't apply the standalone
Kotlin Android plugin). Two settings in `gradle.properties` make the toolchain work:

- `android.disallowKotlinSourceSets=false` — required so KSP (Hilt) can register its
  generated source sets.
- `kotlin-stdlib` is pinned in the root `build.gradle.kts` to a version the built-in
  compiler can read (a transitive dependency otherwise pulls a newer, incompatible stdlib).

DEMO

https://github.com/user-attachments/assets/1a7ea1db-f388-453f-81ad-33d1c65304e9
