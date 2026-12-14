package day07;

import java.util.ArrayList;
import java.util.HashMap;

public class Solver1 {
    ArrayList<String> instructions;
    HashMap<Node, String[]> map = new HashMap<>();
    HashMap<String, Node> nameMap = new HashMap<>();

    public Solver1(ArrayList<String> instructions) {
        this.instructions = instructions;

        createMap();
    }

    public void solve() {
        String[] shovelInstruction = map.get("SHOVEL");

        Node shovel = nameMap.get("SHOVEL");

        // shovel.setLeft(new Node(shovelInstruction[2]));
        // shovel.setRight(new Node(shovelInstruction[4]));

        // Node left = shovel.getLeft();
        // Node right = shovel.getRight();

        // findNode(left);
        // findNode(right);

        findNode(shovel);

        System.out.println("Shovel coords: (" + shovel.getX() + "," + shovel.getY() + ")");
    }

    private void findNode(Node node) {
        // System.out.println(node.name);
        // System.out.println(map.containsKey(node));
        String[] instruction = map.get(node);
        // System.out.println(instruction);

        if (instruction[1].equals("at")) {
            String[] coords = instruction[2].split(",");
            int x = Integer.parseInt(coords[0]);
            int y = Integer.parseInt(coords[1]);

            node.setX(x);
            node.setY(y);
        } else if (instruction[1].equals("between")) {
            Node left = nameMap.get(instruction[2]);
            Node right = nameMap.get(instruction[4]);
            findNode(left);
            findNode(right);
            
            int leftX = left.getX();
            int leftY = left.getY();

            int rightX = right.getX();
            int rightY = right.getY();

            node.setX((leftX + rightX) / 2);
            node.setY((leftY + rightY) / 2);
        } else {
            String[] deltaCoords = instruction[1].split(",");
            int deltaX = Integer.parseInt(deltaCoords[0]);
            int deltaY = Integer.parseInt(deltaCoords[1]);

            Node left = nameMap.get(instruction[3]);
            findNode(left);

            int leftX = left.getX();
            int leftY = left.getY();

            node.setX(leftX + deltaX);
            node.setY(leftY + deltaY);
        }
    }

    private void createMap() {
        for (String instr : instructions) {
            int idx = instr.indexOf(" ");

            String nodeName = instr.substring(0, idx);
            Node node = new Node(nodeName);
            String[] rest = instr.substring(idx + 1).split(" ");

            map.put(node, rest);
            nameMap.put(nodeName, node);
        }
    }
}
