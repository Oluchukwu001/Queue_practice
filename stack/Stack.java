package stack;

public class Stack {
    private Node top;
    private int size;

    public Stack() {
        this.size = 0;
    }

    public void push(Integer value) {
        Node node = new Node(value);
        node.setNext(top);
        top = node;
        size += 1;
    }

    public Integer pop() {
        if (isEmpty()) {
            throw new RuntimeException("Can't pop from an empty stack");
        }
        int value= top.getValue();
        top= top.getTop();
        size -= 1;
        return value;
    }

    public boolean isEmpty() {
        return size == 0;
    }

}
