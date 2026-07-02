package Queue;

public class Node {
    private Integer value;
    private Node next;
    public Node(Integer value){
        this.value=value;
        this.next=null;
    }

    public void setValue(Integer value){
        this.value=value;
    }
    public void setNext(Node next){
        this.next=next;
    }
    public Integer getValue(){
        return this.value;
    }
    public Node getNext(){
        return this.next;
    }
    
    
}
