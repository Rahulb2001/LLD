package com.example.tictactoe.Model;


import lombok.Data;

@Data
public class RowWinning  implements WinningStrategy {


    @Override
    public boolean chekWin(char[][] board, char playerSymbol) {

        for(int row=0;row<3;row++){
            if(board[row][0]==playerSymbol && board[row][1]==playerSymbol && board[row][2]==playerSymbol){
                return true;
            }
        }
        return false;
    }
}
