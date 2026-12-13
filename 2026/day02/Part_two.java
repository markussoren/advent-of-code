package day02;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Part_two {

    public static void main(String[] args) throws FileNotFoundException {
                File file = new File("input.txt");

        Scanner scanner = new Scanner(file);

        Map<Character, Integer> wayPoints = new HashMap<>();

        wayPoints.put('r', 6);
        wayPoints.put('o', 1);
        wayPoints.put('y', 2);
        wayPoints.put('g', 3);
        wayPoints.put('b', 4);
        wayPoints.put('v', 5);

        char currentPos = 'r';

        int total = 0;

        char[] input = scanner.next().toCharArray();

        Character[] path = new Character[input.length];

        for (int i = 0; i < input.length; i++) {
            path[i] = input[i];
        }

        Arrays.sort(path, (ch1, ch2) -> 
            wayPoints.get(ch2).compareTo(wayPoints.get(ch1))
        );

        scanner.close();

        // for (char ch : path) {
        //     System.out.print(ch);
        // }

        // System.out.println();

        for (char target : path) {
            int dist = wayPoints.get(target) - wayPoints.get(currentPos);
            
            if (dist > 0) {
                total += dist;
            } else if (dist < 0) {
                total += 6 + dist;
            } else {
                total += 6;
            }

            currentPos = target;
        }

        System.out.println(total);
    }
}
