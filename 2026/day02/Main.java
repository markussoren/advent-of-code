package day02;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws FileNotFoundException {

        File file = new File("input.txt");

        Scanner scanner = new Scanner(file);

        Map<Character, Integer> wayPoints = new HashMap<>();

        wayPoints.put('r', 0);
        wayPoints.put('o', 1);
        wayPoints.put('y', 2);
        wayPoints.put('g', 3);
        wayPoints.put('b', 4);
        wayPoints.put('v', 5);

        char currentPos = 'r';

        int total = 0;

        char[] path = scanner.next().toCharArray();

        scanner.close();

        //System.out.println(path);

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