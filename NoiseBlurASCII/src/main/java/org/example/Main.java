package org.example;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;


public class Main {

    /**
     * generates an int noise board of any size
     * @param size the dimension
     * @return the noise board
     */
    public static int[][] generateBoard(int size){
        Random randy = new Random();
        int[][] board = new int[size][size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                board[i][j] = randy.nextInt(0,16);
            }
        }
        return board;
    }


    /**
     * smoothens the board by taking the averages of entry i j and its positive neighbours
     * @param board the board
     * @param s the size of the board
     * @return a smoothened board
     */
    public static int[][] smoothenBoard(int[][] board, int s){
        int[][] newBoard = new int[s][s];
        for (int i = 0; i < s; i++) {
            for (int j = 0; j < s; j++) {
                newBoard[i][j] = (int)(1.1*(board[i][j] + board[(i+1)%s][j] + board[i][(j+1)%s] + board[(i+1)%s][(j+1)%s])/4);

                if (newBoard[i][j] > 15) {
                    newBoard[i][j] = 15;
                }
            }
        }
        return newBoard;
    }

    /**
     * displays the board by translating the int board into a char board
     * @param board the int board
     * @param s the size of the board
     */
    public static void display(int[][] board, int s) {
        char[] chars = ".,:;-~+=?*#%&8$@".toCharArray();
        for (int i = 0; i < s; i++) {
            char[] dispRow = new char[s];
            for (int j = 0; j < s; j++) {
                dispRow[j] = chars[board[i][j]];
            }
            System.out.println(Arrays.toString(dispRow));
//            System.out.println(Arrays.toString(board[i]));

        }
        for (int j = 0; j < s; j++) {
            System.out.print("===");
        }
        System.out.print("\n");
    }

    /**
     * counts how often a certain char is on the board
     * @param board the board
     * @param s the boards size
     */
    public static void countFreq(int[][] board, int s) {
        int[] frequencies = new int[16];
        for (int i = 0; i < s; i++) {
            for (int j = 0; j < s; j++) {
                frequencies[board[i][j]]++;
            }
        }
        System.out.println(Arrays.toString(frequencies));
    }

    static void main() {
        Scanner scan = new Scanner(System.in);
        System.out.println("enter size");

        int s = scan.nextInt();

        int[][] board = generateBoard(s);

        for (int i = 0; i < 5; i++) {
            board = smoothenBoard(board,s);
        }
        display(board,s);
        countFreq(board,s);

        Scanner scan2 = new Scanner(System.in);
        String exit;
        do {
            System.out.println("press enter to end");
            exit = scan2.nextLine();
        } while(! exit.isEmpty());
    }
}
