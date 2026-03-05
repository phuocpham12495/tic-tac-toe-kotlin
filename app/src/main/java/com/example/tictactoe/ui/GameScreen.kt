package com.example.tictactoe.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tictactoe.GameState
import com.example.tictactoe.GameViewModel
import com.example.tictactoe.ui.theme.*

@Composable
fun TicTacToeApp(viewModel: GameViewModel) {
    val state by viewModel.uiState.collectAsState()
    val winResult = viewModel.checkWinner()
    val isDraw = viewModel.isDraw()

    MaterialTheme(colorScheme = PremiumDarkColorScheme) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Premium Tic Tac Toe",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = AccentColor,
                    modifier = Modifier.padding(bottom = 32.dp)
                )

                // Responsive layout: Column for portrait, could be Row for landscape
                GameStatus(state, winResult?.winner, isDraw)
                
                Spacer(modifier = Modifier.height(16.dp))

                Board(
                    squares = state.currentSquares,
                    winningLine = winResult?.line ?: emptyList(),
                    onSquareClick = { viewModel.play(it) }
                )

                Spacer(modifier = Modifier.height(32.dp))

                HistoryList(
                    historySize = state.history.size,
                    currentMove = state.currentMove,
                    onJumpTo = { viewModel.jumpTo(it) }
                )
            }
        }
    }
}

@Composable
fun GameStatus(state: GameState, winner: String?, isDraw: Boolean) {
    val text = when {
        winner != null -> "Winner: $winner"
        isDraw -> "Draw!"
        else -> "Next player: ${if (state.isXNext) "X" else "O"}"
    }

    val color = when {
        winner != null -> WinColor
        isDraw -> OColor
        state.isXNext -> XColor
        else -> OColor
    }

    Text(
        text = text,
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold,
        color = color
    )
}

@Composable
fun Board(squares: List<String?>, winningLine: List<Int>, onSquareClick: (Int) -> Unit) {
    Surface(
        color = PanelBg,
        shape = RoundedCornerShape(16.dp),
        shadowElevation = 8.dp
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            for (row in 0..2) {
                Row {
                    for (col in 0..2) {
                        val index = row * 3 + col
                        Square(
                            value = squares[index],
                            isWinning = winningLine.contains(index),
                            onClick = { onSquareClick(index) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun Square(value: String?, isWinning: Boolean, onClick: () -> Unit) {
    val bgColor = if (isWinning) WinColor else PanelBg.copy(alpha = 0.5f)
    val textColor = when {
        isWinning -> BgColor
        value == "X" -> XColor
        value == "O" -> OColor
        else -> TextPrimary
    }

    Box(
        modifier = Modifier
            .size(100.dp)
            .padding(4.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(bgColor)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = value ?: "",
            fontSize = 48.sp,
            fontWeight = FontWeight.ExtraBold,
            color = textColor
        )
    }
}

@Composable
fun HistoryList(historySize: Int, currentMove: Int, onJumpTo: (Int) -> Unit) {
    Surface(
        color = PanelBg,
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth(0.8f).heightIn(max = 200.dp)
    ) {
        LazyColumn(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            item {
                Text(
                    "Move History",
                    color = TextSecondary,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }
            items(historySize) { index ->
                val desc = if (index == 0) "Go to game start" else "Go to move #$index"
                val isActive = index == currentMove
                
                Button(
                    onClick = { onJumpTo(index) },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isActive) AccentColor else BgColor
                    ),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = desc,
                        color = if (isActive) BgColor else TextSecondary
                    )
                }
            }
        }
    }
}
