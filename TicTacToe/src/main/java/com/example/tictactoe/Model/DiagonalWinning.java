package com.example.tictactoe.Model;

public class DiagonalWinning implements WinningStrategy{
    @Override
    public boolean chekWin(char[][] board, char playerSymbol) {

        // Check main diagonal (i, i)
        boolean mainDiagonalWin = true;
        for (int i = 0; i < board.length; i++) {
            if (board[i][i] != playerSymbol) {
                mainDiagonalWin = false;
                break;
            }
        }
        if (mainDiagonalWin) {
            return true;
        }

        // Check anti-diagonal (i, size - 1 - i)
        boolean antiDiagonalWin = true;
        int size = board.length;
        for (int i = 0; i < size; i++) {
            if (board[i][size - 1 - i] != playerSymbol) {
                antiDiagonalWin = false;
                break;
            }
        }
        if (antiDiagonalWin) {
            return true;
        }

        return false;
    }
}