import java.io.FileNotFoundException;

public class Solver {

    int totalSquares = 0;
    char[][] forest;

    public Solver(char[][] matrix) {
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
        for (int i = col + 1; i < forest[row].length; i++) {
            if (forest[row][i] == '#') {
                //System.out.println("Found second # @" + "(" + row + "," + i + ")");
                int side = i - col;
                int nextRow = row + side;

                // System.out.println("row: " + row);
                // System.out.println("i: " + i);
                // System.out.println("col: " + col);
                // System.out.println("nextRow: " + nextRow);

                if (nextRow < forest.length && forest[nextRow][col] == '#' && forest[nextRow][i] == '#') {
                    //System.out.println("Square found!");
                    // System.out.println("forest[nextRow][col]: " + forest[nextRow][col]);
                    // System.out.println("forest[nextRow][i]: " + forest[nextRow][i]);
                    totalSquares++;
                }
            }
        }
    }
}
