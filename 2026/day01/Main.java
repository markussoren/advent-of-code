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

        
        System.out.println(System.getProperty("user.dir"));

        File file = new File("test.txt");

        Scanner scanner = new Scanner(file);

        while (scanner.hasNext()) {
            String line = scanner.nextLine();
            Integer nbr = Integer.parseInt(line);

            ids.put(nbr, ids.getOrDefault(nbr, 0) + 1);
        }

        scanner.close();

        List<Map.Entry<Integer, Integer>> result = ids.entrySet()
            .stream()
            .sorted(Map.Entry.comparingByValue())
            .collect(Collectors.toList());

        Collections.reverse(result);

        //System.out.println(ids);

        for (int i = 0; i < 3; i++) {
            System.out.println(result.get(i).getKey());
        }

        //System.out.println(result);
    }

}