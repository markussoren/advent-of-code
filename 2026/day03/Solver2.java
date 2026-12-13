package day03;

import java.io.FileNotFoundException;

public class Solver2 {

    int totalSquares = 0;
    char[][] forest;

    public Solver2(char[][] matrix) {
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

        // System.out.println("maxLength: " + maxLength);

        for (int l = 1; l < maxLength; l++) {
            int maxOffset = Math.min(forest.length - row - l, col +1);
            for (int offset = 0; offset < maxOffset; offset++) {
            //int offset = 0;

                // System.out.println("second row: " + (row + offset));
                // System.out.println("second col: " + (col + l));

                // System.out.println("third row: " + (row + l + offset));
                // System.out.println("third col: " + (col + l - offset));

                // System.out.println("fourth row: " + (row + l));
                // System.out.println("fourth col: " + (col - offset));

                char secondCorner = forest[row + offset][col + l];
                char thirdCorner  = forest[row + l + offset][col + l - offset];
                char fourthCorner = forest[row + l][col - offset];

                // System.out.println(secondCorner);
                // System.out.println(thirdCorner);
                // System.out.println(fourthCorner);

                if (secondCorner == '#' && thirdCorner == '#' && fourthCorner == '#') {
                    totalSquares++;
                }
            }
        }
    }
}
