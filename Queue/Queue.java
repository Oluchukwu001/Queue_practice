package Queue;

public class Queue {
    private int size;
    private Node front;
    private Node back;

    public Queue() {
        this.size = 0;
        this.front = null;
        this.back = null;
    }

    public void form(Integer value) {
        Node node = new Node(value);
        if (front == null && back == null) {
            front = node;
            back = node;
            size += 1;
        } else {
            back.setNext(node);
            back = node;
            size += 1;
        }

    }

    public Integer deQueue() {
        if (front == null) {
            throw new RuntimeException("Queue is empty");
        }
        Integer value = front.getValue();
        front = front.getNext();
        size -= 1;
        if (front == null) {
            back = null;
        }
        return value;
    }
}
