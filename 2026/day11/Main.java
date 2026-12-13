package day11;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("test.txt");

        Scanner scanner = new Scanner(file);

        List<String> instructions = new ArrayList<>();

        while (scanner.hasNext()) {
            String line = scanner.nextLine();

            instructions.add(line);
        }

        scanner.close();

        System.out.println(instructions);

        Solver1 solver1 = new Solver1(instructions);
    }
}