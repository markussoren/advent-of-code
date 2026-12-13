package day01;

import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

public class Main {

    public static void main(String[] args) throws FileNotFoundException {
        Map<Integer, Integer> ids = new HashMap<>();

        File file = new File("input.txt");

        Scanner scanner = new Scanner(file);

        while (scanner.hasNext()) {
            String line = scanner.nextLine();
            Integer nbr = Integer.parseInt(line);

            ids.put(nbr, ids.getOrDefault(nbr, 0) + 1);
        }

        scanner.close();

        List<Map.Entry<Integer, Integer>> result = ids.entrySet()
            .stream()
            //.sorted(Collections.reverseOrder(Map.Entry.comparingByValue()))   // sorts the map by values (descending order)
            .sorted(Map.Entry.comparingByValue())                               // sorts the map by values (ascending order)
            .limit(3)
            .collect(Collectors.toList());

        //Collections.reverse(result);

        //System.out.println(ids);

        int product = 1;

        for (int i = 0; i < 3; i++) {
            int n = result.get(i).getKey();
            product = product * n;
            System.out.println(n);
        }

        System.out.println(product);

        System.out.println(result);
    }

}