public class Main {

    public static void main(String[] args) {
        Stack stack= new Stack();
        stack.insert(2);
        stack.insert(1);
        stack.insert(0);
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.getSize());
    }

}