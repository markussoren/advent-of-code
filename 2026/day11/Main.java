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

        //System.out.println(instructions);

        int x = instructions.get(0).indexOf("if");
        //System.out.println(x);

        String[] str = instructions.get(0).split(" ");
        // for (String s : str) {
        //     System.out.println(s);
        // }

        Solver1 solver1 = new Solver1(instructions);
        solver1.solve();
    }
}