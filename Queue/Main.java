package Queue;

public class Main {
    public static void main(String []args){
        Queue queue = new Queue();
        queue.form(1);
        queue.form(2);
        queue.form(3);
        queue.form(4);
        queue.form(5);
        System.out.println(queue.deQueue());
        System.out.println(queue.deQueue());
        System.out.println(queue.deQueue());
        System.out.println(queue.deQueue());
        System.out.println(queue.deQueue());
        System.out.println(queue.deQueue());
    }
}
