package day04;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("input.txt");

        Scanner scanner = new Scanner(file);

        List<String> barcodes = new ArrayList<>();

        while (scanner.hasNext()) {
            String line = scanner.nextLine();

            barcodes.add(line);
        }

        scanner.close();

        Solver1 solver1 = new Solver1(barcodes);
        Solver2 solver2 = new Solver2(barcodes);

        //solver1.solve();
        solver2.solve();
    }
}
