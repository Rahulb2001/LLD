package com.example.tictactoe.Model;


import lombok.Getter;

@Getter
public enum GameCondition {

    IN_PROGRESS,
    DRAW,
    X_WON,
    O_WON,;

    public String toString() {
        switch (this) {
            case IN_PROGRESS:
                return "In Progress";
            case DRAW:
                return "Draw";
            case X_WON:
                return "X Won";
            case O_WON:
                return "O Won";
            default:
                return "";
        }
    }
}
