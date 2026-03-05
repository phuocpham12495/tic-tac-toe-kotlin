# Code Walkthrough: Tic Tac Toe (Kotlin Android/Compose)

## Persona: Senior Developer Mentor

This document highlights critical structural patterns applied to our Jetpack Compose port.

### 1. State Hoisting
Like React, we "hoist" state to the highest necessary component. Rather than the `Square` inherently knowing what it displays, it receives its value and an `onClick` lambda from `Board`, which receives it from `GameScreen`, which extracts it from the `ViewModel`.
```kotlin
// From GameScreen.kt
@Composable
fun Square(value: String?, isWinning: Boolean, onClick: () -> Unit) {
    // Pure UI rendering based on parameters
    Box(modifier = Modifier.clickable(onClick = onClick)) {
        Text(text = value ?: "")
    }
}
```

### 2. Immutability in `MutableStateFlow`
Kotlin's `data class` enables us to use the `.copy()` function. When we update the `_uiState` in the ViewModel, we do not modify the array in place. We replace it.
```kotlin
// From GameViewModel.kt
_uiState.update { currentState ->
    // 1. Create a clone
    val newHistory = currentState.history.subList(0, currentState.currentMove + 1).toMutableList()
    newHistory.add(squares)
    
    // 2. Return the copy. The engine detects the reference change and recomposes the UI automatically.
    currentState.copy(
        history = newHistory,
        currentMove = currentState.currentMove + 1
    )
}
```

### 3. Declarative UI over XML
We avoided Android's traditional XML layout engine (`findViewById`) entirely, opting for Compose functions.
```kotlin
// From MainActivity.kt
setContent {
    val viewModel: GameViewModel = viewModel()
    TicTacToeApp(viewModel)
}
```
This paradigm is fundamentally identical to `root.render(<App />)` in our React app, reinforcing consistency across language barriers.
