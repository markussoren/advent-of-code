package day07;

import java.util.ArrayList;
import java.util.HashMap;

public class Solver1 {
    ArrayList<String> instructions;
    HashMap<String, Node> map = new HashMap<>();

    public Solver1(ArrayList<String> instructions) {
        this.instructions = instructions;
        createMap();
    }

    public void solve() {
        Node shovel = map.get("SHOVEL");

        findNode(shovel);

        System.out.println("Shovel coords: (" + shovel.getX() + "," + shovel.getY() + ")");
    }

    private void findNode(Node node) {
        if (node.isFound()) {
            return;
        }

        String[] instruction = node.getInstruction();

        if (instruction[1].equals("at")) {
            String[] coords = instruction[2].split(",");
            int x = Integer.parseInt(coords[0]);
            int y = Integer.parseInt(coords[1]);

            node.setX(x);
            node.setY(y);
        } else if (instruction[1].equals("between")) {
            Node left = map.get(instruction[2]);
            Node right = map.get(instruction[4]);
            
            findNode(left);
            findNode(right);

            node.setX((left.getX() + right.getX()) / 2);
            node.setY((left.getY() + right.getY()) / 2);
        } else {
            String[] deltaCoords = instruction[1].split(",");
            int deltaX = Integer.parseInt(deltaCoords[0]);
            int deltaY = Integer.parseInt(deltaCoords[1]);

            Node left = map.get(instruction[3]);

            findNode(left);

            node.setX(left.getX() + deltaX);
            node.setY(left.getY() + deltaY);
        }

        node.setFound();
    }

    private void createMap() {
        for (String instr : instructions) {
            int idx = instr.indexOf(" ");

            String nodeName = instr.substring(0, idx);
            String[] rest = instr.substring(idx + 1).split(" ");

            Node node = new Node(nodeName, rest);

            map.put(nodeName, node);
        }
    }
}
