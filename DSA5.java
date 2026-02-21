class Node{
    int data;
    Node next;
    Node(int d){
        data=d;
        next=null;
    }
}
class Stackusinglinkedlist{
    Node top;
    void push(int d){
        Node n=new Node(d);
            n.next=top;
            top=n;
    }
    void pop(){
        if(top==null) System.out.println("Stack is empty");
        else{
            top=top.next;
        }
    }
    void peek(){
        if(top==null) System.out.println("Stack is empty");
        else{
            System.out.println(top.data);
        }
    }
    boolean isempty(){
        return (top==null);
    }
    void display(){
        if(top==null) System.out.println("Stack is empty");
        else{
            Node t=top;
            while(t!=null){
                System.out.println(t.data);
                t=t.next;
            }
        }
    }
    void search(int target){
        Node t=top;
        boolean bool=false;
        while(t!=null){
            if(t.data==target){
                bool=true;
                System.out.println("The element found");
            }
            t=t.next;
        }
        if(!bool) System.out.println("Element not found");
    }
}
public class DSA5 {
    public static void main(String[] args) {
        Stackusinglinkedlist s=new Stackusinglinkedlist();
        s.push(5);
        s.push(6);
        s.peek();
        //s.pop();
        s.display();
        System.out.println(s.isempty());
        s.search(7);
    }
}
