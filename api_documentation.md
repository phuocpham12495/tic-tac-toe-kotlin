# Component API Documentation (Kotlin)

## Persona: Technical Writer

This Android application uses Jetpack Compose and `ViewModel` architectures rather than network endpoints. Below are the internal "API" definitions.

### `GameViewModel` Class API
Handles pure state data and validation, extending `androidx.lifecycle.ViewModel`.
- `val uiState: StateFlow<GameState>`: The unidirectional stream of state data emitting `GameState` objects.
- `fun play(index: Int)`: Mutates state, making a move at the specified index.
- `fun jumpTo(move: Int)`: Updates the `currentMove` pointer for time-travel.
- `fun checkWinner(squares: List<String?>): WinResult?`: Returns a data object with `winner` and `line` lists if won.
- `fun isDraw(): Boolean`: Validates draw conditions dynamically against current state.

### `GameState` Data Class Schema
- `history: List<List<String?>>`: Immutable 2D array representing states across time.
- `currentMove: Int`: Pointer to the active history slice.
- `currentSquares: List<String?>`: (Computed Property) Syntactical sugar for `history[currentMove]`.
- `isXNext: Boolean`: (Computed Property) Derived dynamically from `currentMove % 2`.

### UI Composables API
- `@Composable fun TicTacToeApp(viewModel: GameViewModel)`: Main entry point. Expects the injected ViewModel.
- `@Composable fun Board(squares: List<String?>, winningLine: List<Int>, onSquareClick: (Int) -> Unit)`: Stateless UI receiving pure data lists and a callback lambda.
- `@Composable fun Square(value: String?, isWinning: Boolean, onClick: () -> Unit)`: Render element for individual grid spaces reflecting state properties onto Material elements.
- `@Composable fun HistoryList(historySize: Int, currentMove: Int, onJumpTo: (Int) -> Unit)`: Displays the `LazyColumn` for time-travel.
