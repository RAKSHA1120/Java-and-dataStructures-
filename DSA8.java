class Node{
    int data;
    Node next,prev;
    Node(int d){
        data=d;
        next=null;
        prev=null;
    }
}
class Doubleendedqueue{
    Node front,rear;
    void enqueueatfront(int d){
        Node n=new Node(d);
        if(front==null) front=rear=n;
        else{
            n.next=front;
            front.prev=n;
            front=n;
        } 
    }
    void enqueueatrear(int d){
        Node n=new Node(d);
        if(rear==null) front=rear=n;
        else{
            n.prev=rear;
            rear.next=n;
            rear=n;
        }
    }
    void dequeueatfront(){
        if(front==null) System.out.println("Queue is empty");
        else{
            front=front.next;
            front.prev=null;
        }
    }
    void dequeueatrear(){
        if(front==null) System.out.println("Queue is empty");
        else{
            rear=rear.prev;
            rear.next=null;
        }
    }
    void peekatfront(){
        if(front==null) System.out.println("Queue is empty");
        else{
            System.out.println("The data at front is:"+front.data);
        }
    }
    void peekatrear(){
        if(front==null) System.out.println("Queue is empty");
        else{
            System.out.println("The data at rear is:"+rear.data);
        }
    }
    void display(){
        if(front==null) System.out.println("Queue is empty");
        else{
            Node t=front;
            while(t!=null){
                System.out.println(t.data);
                t=t.next;
            }
        }
    }
}
public class DSA8 {
    public static void main(String[] args) {
        Doubleendedqueue dq=new Doubleendedqueue();
        dq.enqueueatfront(4);
        dq.enqueueatfront(2);
        dq.enqueueatrear(6);
        dq.peekatfront();
        dq.peekatrear();
       // dq.dequeueatfront();
        //dq.dequeueatrear();
        dq.display();
    }
}
