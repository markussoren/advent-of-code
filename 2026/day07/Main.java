package day07;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("input.txt");

        Scanner scanner = new Scanner(file);

        ArrayList<String> instructions = new ArrayList<>();

        while (scanner.hasNext()) {
            String line = scanner.nextLine();

            instructions.add(line);
        }

        scanner.close();

        Solver1 solver1 = new Solver1(instructions);

        solver1.solve();
    }
}