package com.example.tictactoe.Model;


import lombok.Data;

@Data
public class ColumnWinning implements WinningStrategy{
    @Override
    public boolean chekWin(char[][] board, char playerSymbol) {

        for (int col = 0; col < 3; col++) {
            if (board[0][col] == playerSymbol &&
                board[1][col] == playerSymbol &&
                board[2][col] == playerSymbol) {
                return true;
            }
        }

        return false;
    }
}
