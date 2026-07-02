public class Node {
    private int value;
    private Node top;

    public Node(int value) {
        this.value = value;
        this.top = null;
    }

    public void setValue(int value){
        this.value=value;
    }

    public int getValue() {
        return value;
    }

    public Node getTop() {
        return top;
    }

    public void setTop(Node top) {
        this.top = top;
    }
}
