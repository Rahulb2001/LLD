package com.example.tictactoe.Model;


import lombok.Data;
import lombok.Getter;

@Getter
public enum Symbols {
    X,
    O,
    EMPTY;

    public char getSymbol() {
        switch (this) {
            case X:
                return 'X';
            case O:
                return 'O';
            case EMPTY:
                return '_';
            default:
                return ' ';
        }
    }
}
