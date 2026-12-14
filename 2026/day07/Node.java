package day07;

public class Node {
    public String name;
    private String[] instruction;

    private boolean found = false;

    private int x, y;

    public Node(String name, String[] instruction) {
        this.name = name;
        this.instruction = instruction;
    }

    public String[] getInstruction() {
        return instruction;
    }

    public boolean isFound() {
        return found;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setFound() {
        found = true;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }
}
