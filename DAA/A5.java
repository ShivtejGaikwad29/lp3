package daa;

import java.util.Scanner;

class Nqueenswithfirstqplaced {

    // printing the board
    void PrintBoard(int[][] board, int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    // safe to place a queen
    boolean SafePlace(int[][] board, int row, int col, int n) {
        for (int i = 0; i < n; i++) {
            if (board[i][col] == 1) {
                return false;
            }
        }

        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 1) {
                return false;
            }
        }
        for (int i = row + 1, j = col + 1; i < n && j < n; i++, j++) {
            if (board[i][j] == 1) {
                return false;
            }
        }

        for (int i = row - 1, j = col + 1; i >= 0 && j < n; i--, j++) {
            if (board[i][j] == 1) {
                return false;
            }
        }
        for (int i = row + 1, j = col - 1; i < n && j >= 0; i++, j--) {
            if (board[i][j] == 1) {
                return false;
            }
        }
        return true;
    }

    // solve n queens
    boolean SolveNqueen(int[][] board, int row, int n) {
        if (row == n) {
            return true;
        }

        boolean alreadyplaced = false;
        for (int i = 0; i < n; i++) {
            if (board[row][i] == 1) {
                alreadyplaced = true;
                break;
            }
        }

        if (alreadyplaced) {
            return SolveNqueen(board, row + 1, n);
        }

        for (int col = 0; col < n; col++) {
            if (SafePlace(board, row, col, n)) {
                board[row][col] = 1;
                if (SolveNqueen(board, row + 1, n)) {
                    return true;
                }
                board[row][col] = 0;
            }
        }
        return false;
    }
}

public class A5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the borad size : ");
        int n = sc.nextInt();
        int[][] board = new int[n][n];

        System.out.println("Enter the firstrow position for queen : ");
        int firstrow = sc.nextInt();

        System.out.println("Enter the firstcol position for queen : ");
        int firstcol = sc.nextInt();

        board[firstrow][firstcol] = 1;

        Nqueenswithfirstqplaced nq = new Nqueenswithfirstqplaced();

        if (nq.SolveNqueen(board, 0, n)) {
            System.out.println("Final matrix");
            nq.PrintBoard(board, n);
        } else {
            System.out.println("No any solution for this input " + firstrow + " " + firstcol);
        }
        sc.close();

    }
    
}