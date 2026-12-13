package day03;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {

        File file = new File("input.txt");

        Scanner scanner = new Scanner(file);

        List<char[]> lines = new ArrayList<>();

        while (scanner.hasNext()) {
            char[] line = scanner.nextLine().toCharArray();

            lines.add(line);
        }

        scanner.close();

        char[][] forest = new char[lines.size()][lines.get(0).length];

        for (int m = 0; m < forest.length; m++) {
            for (int n = 0; n < forest[0].length; n++) {
                forest[m][n] = lines.get(m)[n];
                //System.out.print(forest[m][n]);
            }
        }

        Solver1 solver = new Solver1(forest);
        Solver2 solver2 = new Solver2(forest);
        
        //solver.solve();
        solver2.solve();
    }
}