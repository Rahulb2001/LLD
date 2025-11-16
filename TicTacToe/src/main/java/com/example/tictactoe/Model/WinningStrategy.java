package com.example.tictactoe.Model;

public interface WinningStrategy {

    public boolean chekWin(char[][] board, char playerSymbol);
}
