package com.arrayspoc;
import java.util.Scanner;

public class TicTacToe {

    static char[] board = {
        ' ', ' ', ' ',
        ' ', ' ', ' ',
        ' ', ' ', ' '
    };

    static Scanner sc = new Scanner(System.in);

    // Display the board
    static void displayBoard() {
        System.out.println();
        System.out.println(" " + board[0] + " | " + board[1] + " | " + board[2]);
        System.out.println("---+---+---");
        System.out.println(" " + board[3] + " | " + board[4] + " | " + board[5]);
        System.out.println("---+---+---");
        System.out.println(" " + board[6] + " | " + board[7] + " | " + board[8]);
        System.out.println();
    }
 
    // Check winner
    static boolean checkWinner(char player) {

        // Rows
        if (board[0] == player && board[1] == player && board[2] == player)
            return true;

        if (board[3] == player && board[4] == player && board[5] == player)
            return true;

        if (board[6] == player && board[7] == player && board[8] == player)
            return true;

        // Columns
        if (board[0] == player && board[3] == player && board[6] == player)
            return true;

        if (board[1] == player && board[4] == player && board[7] == player)
            return true;

        if (board[2] == player && board[5] == player && board[8] == player)
            return true;

        // Diagonals
        if (board[0] == player && board[4] == player && board[8] == player)
            return true;

        if (board[2] == player && board[4] == player && board[6] == player)
            return true;

        return false;
    }

    // Check whether board is full
    static boolean checkDraw() {
        for (int i = 0; i < board.length; i++) {
            if (board[i] != 'X' && board[i] != 'O') {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {

        char player = 'X';

        System.out.println("===== TIC TAC TOE =====");
        System.out.println("Now your Game id started!!");

        for (int turn = 1; turn <= 9; turn++) {

            displayBoard();

            System.out.println("Player " + player + ", enter position (1-9): ");
            int position = sc.nextInt();

            // Validate position
            if (position < 1 || position > 9) {
                System.out.println("Invalid position! Try again.");
                turn--;
                continue;
            }

            int index = position - 1;

            // Check whether position is already occupied
            if (board[index] == 'X' || board[index] == 'O') {
                System.out.println("Position already occupied! Try again.");
                turn--;
                continue;
            }

            // Place X or O
            board[index] = player;

            // Check winner
            if (checkWinner(player)) {
                displayBoard();
                System.out.println("🎉 Player " + player + " wins!");
                break;
            }

            // Check draw
            if (checkDraw()) {
                displayBoard();
                System.out.println("Game Draw!");
                break;
            }

            // Change player
            if (player == 'X') {
                player = 'O';
            } else {
                player = 'X';
            }
        }

        sc.close();
    }
}
//TicTacToe project update