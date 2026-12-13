package day03;

import java.io.FileNotFoundException;

public class Solver1 {

    int totalSquares = 0;
    char[][] forest;

    public Solver1(char[][] matrix) {
        forest = matrix;
    }

    public void solve() throws FileNotFoundException {
        for (int j = 0; j < forest.length; j++) {
            for (int k = 0; k < forest[j].length; k++) {
                if (k < (forest[j].length - 1) && forest[j][k] == '#') {
                    //System.out.println("Found first # @" + "(" + j + "," + k + ")");
                    checkIfSquare(j, k);
                }
            }
        }

        System.out.println("\n" + "total squares = " + totalSquares);
    }

    

    public void checkIfSquare(int row, int col) {
        int colsToTheRight = forest[row].length - col;
        int rowsDownRemaining = forest.length - row;

        int maxLength = Math.min(colsToTheRight, rowsDownRemaining);

        for (int l = 1; l < maxLength; l++) {
            char secondCorner = forest[row][col + l];
            char thirdCorner  = forest[row + l][col + l];
            char fourthCorner = forest[row + l][col];

            if (secondCorner == '#' && thirdCorner == '#' && fourthCorner == '#') {
                totalSquares++;
            }
        }
    }
}
