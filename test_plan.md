# QA Test Plan (Kotlin Android)

## Persona: QA Architect

### Unit Test Patterns
Use JUnit 4 to test `GameViewModel` logic.
- `checkWinner(squares)`: Provide Kotlin `List<String?>` mocks of size 9. Verify the returned `WinResult` object correctly populates the winner string ("X" or "O") and the index list.
- `jumpTo(move)`: Generate a 5-element deep history `uiState.value`, call `jumpTo(2)`. Assert `uiState.value.currentMove == 2`. Follow with a `play()`. Assert history array size was truncated accurately based on subList boundaries.

### Integration Test Scenarios
- **Flow Observation Wiring**: Start a Jetpack Compose UI Test (`createComposeRule()`). Provide a real `GameViewModel`. Perform a `composeTestRule.onNodeWithText("Go to move #1").performClick()`. Assert the `ViewModel` implicitly updated state.

### E2E Test Flows with User Stories
Testing natively via Espresso or Compose UI testing frameworks.
- **User Story**: As a user on my phone, I want to tap UI buttons to play the game and immediately visually see the changes applied.
  - **Steps**:
    1. Run `AssembleDebug` to Emulator or Hardware.
    2. Tap top-left square. "X" appears in pink font.
    3. Tap top-middle square. "O" appears in teal.
    4. Tap center square. "X" appears.
    5. Tap top-right square. "O" appears.
    6. Tap bottom-right square. "X" appears.
    7. Verify status label reads "Winner: X" in green font.
    8. Scroll down history LazyColumn. Tap "Go to move #3".
    9. Verify board reflects state exactly at move 3, removing subsequent moves.

### CI/CD Pipeline Configuration (Proposed)
```yaml
name: Android CI
on: [push, pull_request]
jobs:
  build:
    runs-on: ubuntu-latest
    steps:
    - uses: actions/checkout@v3
    - name: set up JDK 17
      uses: actions/setup-java@v3
      with:
        java-version: '17'
        distribution: 'temurin'
    - name: Run Tests
      run: ./gradlew test
    - name: Build Debug APK
      run: ./gradlew assembleDebug
```
