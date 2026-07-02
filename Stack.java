public class Stack {
    private  Node top;
    private int size;
    public void insert(int value){
        Node node=new Node(value);
        node.setTop(top);
        top=node;
        size+=1;
    }

    public int pop(){
        if(top==null){
            System.out.println("Stack is empty");
        }
        int value = 0;
        if(top!=null) {
            value = top.getValue();
            top = top.getTop();
            size-=1;
        }
        return value;
    }

    public int getSize(){
        return this.size;
    }
}

