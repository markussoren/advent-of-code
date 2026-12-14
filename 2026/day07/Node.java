package day07;

public class Node implements Comparable<Node> {
    public String name;
    private Node left;
    private Node right;

    private int x, y;

    public Node(String name) {
        this.name = name;
    }

    public void setLeft(Node left) {
        this.left = left;
    }

    public void setRight(Node right) {
        this.right = right;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public Node getLeft() {
        return left;
    }

    public Node getRight() {
        return right;
    }

    public boolean onlyOneChild() {
        return (left != null && right == null);
    }

    public boolean isLeaf() {
        return (left == null && right == null);
    }

    @Override
    public int compareTo(Node other) {
        return name.compareTo(other.name);
    }
}
