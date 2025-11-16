package com.example.tictactoe.Model;

import lombok.Data;

@Data
public class Board {

    char[][] cell;
    int size;

    Players players;
    GameCondition gameCondition;
    public Board(int size) {
        this.size = size;
        cell = new char[size][size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                // Using Symbols.EMPTY.getSymbol() (which is now '_') for consistency
                cell[i][j] = Symbols.EMPTY.getSymbol();
            }
        }
    }

    //Validation of move
    public boolean isValidMove(int row, int col) {
        if (row < 0 || row >= size || col < 0 || col >= size) {
            return false;
        }
        return isCellEmpty(row, col);
    }

    public boolean isCellEmpty(int row, int col) {
        return cell[row][col] == Symbols.EMPTY.getSymbol();
    }


    public void makeMove(int row, int col, Symbols symbol) {
        // FIX: Logic corrected to check for a valid move
        if(!isValidMove(row, col)) {
            throw new IllegalArgumentException("Invalid move: Cell is already occupied or out of bounds.");
        }else{
            cell[row][col] = symbol.getSymbol();
        }

    }

    public boolean isBoardFull() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (isCellEmpty(i, j)) {
                    return false;
                }
            }
        }
        return true;
    }

    public void printBoard() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                System.out.print(cell[i][j]);
                if (j < size - 1) {
                    System.out.print(" | ");
                }
            }
            System.out.println();
            if (i < size - 1) {
                System.out.println("---------");
            }
        }
    }

}