package com.example.tictactoe

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class GameState(
    val history: List<List<String?>> = listOf(List(9) { null }),
    val currentMove: Int = 0
) {
    val currentSquares: List<String?> get() = history[currentMove]
    val isXNext: Boolean get() = currentMove % 2 == 0
}

data class WinResult(val winner: String, val line: List<Int>)

class GameViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(GameState())
    val uiState: StateFlow<GameState> = _uiState.asStateFlow()

    fun play(index: Int) {
        val state = _uiState.value
        val squares = state.currentSquares.toMutableList()
        val winData = checkWinner(squares)

        if (squares[index] != null || winData != null) return

        squares[index] = if (state.isXNext) "X" else "O"

        _uiState.update { currentState ->
            val newHistory = currentState.history.subList(0, currentState.currentMove + 1).toMutableList()
            newHistory.add(squares)
            currentState.copy(
                history = newHistory,
                currentMove = currentState.currentMove + 1
            )
        }
    }

    fun jumpTo(move: Int) {
        val state = _uiState.value
        if (move in 0 until state.history.size) {
            _uiState.update { it.copy(currentMove = move) }
        }
    }

    fun checkWinner(squares: List<String?> = _uiState.value.currentSquares): WinResult? {
        val lines = listOf(
            listOf(0, 1, 2), listOf(3, 4, 5), listOf(6, 7, 8), // Rows
            listOf(0, 3, 6), listOf(1, 4, 7), listOf(2, 5, 8), // Cols
            listOf(0, 4, 8), listOf(2, 4, 6)                   // Diagonals
        )
        for (line in lines) {
            val (a, b, c) = line
            if (squares[a] != null && squares[a] == squares[b] && squares[a] == squares[c]) {
                return WinResult(squares[a]!!, line)
            }
        }
        return null
    }

    fun isDraw(): Boolean {
        val squares = _uiState.value.currentSquares
        return checkWinner(squares) == null && !squares.contains(null)
    }
}
