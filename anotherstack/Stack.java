package anotherstack;

public class Stack {
    private int size;
    private int top;
    private int[] stack;
    public Stack(int size){
        this.stack=new int[size];
    }

    public void push(int value){
        if(!isFull()) {
            stack[top] = value;
            size++;
            top++;
        }
    }

    public int pop(){
        if(isEmpty()){
            throw new RuntimeException("Stack is empty");
        }
        int value= stack[--top];
        size--;
        return value;
    }
    public boolean isFull(){
        return top==stack.length;
    }
    public boolean isEmpty(){
        return stack.length==0;
    }
}
