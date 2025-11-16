package com.example.tictactoe.Model;

import java.util.ArrayList;
import java.util.List;

public class Game {

    Board board;
    Players player1;
    Players player2;
    Players currentPlayer;
    int size = 3;
    List<WinningStrategy> winningStrategies;

    public Game(Players player1, Players player2) {
        this.board = new Board(size);
        this.player1 = player1;
        this.player2 = player2;
        this.currentPlayer = player1;

        // Strategy Pattern Implementation: Initialize list of strategies
        this.winningStrategies = new ArrayList<>();
        this.winningStrategies.add(new RowWinning());
        this.winningStrategies.add(new ColumnWinning());
        this.winningStrategies.add(new DiagonalWinning());
        this.board.setGameCondition(GameCondition.IN_PROGRESS);
    }

    public void startGame(int row, int col) {

        try {
            board.makeMove(row, col, currentPlayer.getSymbol());

            // Check winning condition after making a move
            GameCondition condition = checkGameCondition();
            board.setGameCondition(condition);

            if (condition == GameCondition.IN_PROGRESS) {
                switchPlayer();
            } else {
                // Game is over (Win or Draw)
            }
        } catch (IllegalArgumentException e) {
            // Handle invalid move gracefully (e.g., print message, don't switch player)
            System.out.println(e.getMessage());
        }
    }

    private void switchPlayer() {
        currentPlayer = (currentPlayer == player1) ? player2 : player1;
    }

    private GameCondition checkGameCondition() {
        // Strategy Pattern: Iterate over all winning strategies
        for (WinningStrategy strategy : winningStrategies) {
            if (strategy.chekWin(board.getCell(), currentPlayer.getSymbol().getSymbol())) {
                // If the CURRENT player wins
                return (currentPlayer.getSymbol() == Symbols.X) ? GameCondition.X_WON : GameCondition.O_WON;
            }
        }

        // Check for Draw
        if (board.isBoardFull()) {
            return GameCondition.DRAW;
        }

        // Otherwise, the game is still in progress
        return GameCondition.IN_PROGRESS;
    }


    public Players getCurrentPlayer() {
        return currentPlayer;
    }

    // Updated to return the stored game condition
    public GameCondition getGameCondition() {
        return board.getGameCondition();
    }
}