# ADR 001: Initial Architecture (Kotlin Android)

## Persona: Architecture Auditor

### Status
Accepted

### Context
We need to build a Tic Tac Toe native Android application. It must replicate the premium aesthetic and "time-travel" functionality (undoing history) established in the previous web ports.

### Decision
- **Pattern Chosen**: Model-View-ViewModel (MVVM) with Unidirectional Data Flow (UDF).
- **UI Toolkit**: Jetpack Compose. Modern Android no longer relies implicitly on XML layouts. Compose aligns functionally with the declarative React/Vue architectures we've previously built.
- **State Management**: Android `ViewModel`. We will expose a single `MutableStateFlow<GameState>` that Compose observes via `collectAsState()`. This guarantees thread-safety and lifecycle-awareness on Android devices.
- **Styling**: `MaterialTheme` utilizing custom `Colors` overriden to match our `#0f172a` backgrounds and pink/teal accent hexes.

### Consequences
- Requires Android Studio or a configured Gradle environment to build correctly.
- Strongly typed language (Kotlin) ensures fewer runtime data mutation bugs compared to the JS variations.
- Declarative code is easier for React developers to understand (fulfilling educational objectives).
