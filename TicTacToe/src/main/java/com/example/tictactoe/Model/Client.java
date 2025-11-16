package com.example.tictactoe.Model;

import java.util.Scanner;

public class Client {

    public static void main(String[] args) {


        Players player1=new Players(1,"Rahul",Symbols.X);
        Players player2=new Players(2,"Simran",Symbols.O);
        Game game=new Game(player1,player2);

        Scanner sc=new Scanner(System.in);

        // FIX: The loop condition now correctly checks the game state
        while(game.getGameCondition().equals(GameCondition.IN_PROGRESS)){

            System.out.printf("Current Player: %s%n",game.getCurrentPlayer().getName());

            System.out.println("Board State:");
            game.board.printBoard();
            System.out.println("Enter your move (row and column): ");

            int row= sc.nextInt();
            int col= sc.nextInt();

            game.startGame(row,col);
        }

        // Print final game result and board
        System.out.println("\n--- GAME OVER ---");
        System.out.printf("Result: %s%n", game.getGameCondition().toString());
        System.out.println("Final Board State:");
        game.board.printBoard();
        sc.close();
    }
}