class Node{
    int data;
    Node next;
    Node(int d){
        data=d;
        next=null;
    }
}
class Circularqueue{
    Node front,rear;
    void enqueue(int d){
        Node n=new Node(d);
        if(front==null){
            front=rear=n;
        }
        else{
            n.next=rear.next;
            rear.next=n;
            rear=n;
        }
    }
    void dequeue(){
        if(front==null) System.out.println("Queue is empty");
        else if(front==rear) front=rear=null;
        else{
            rear.next=front.next.next;
            front=front.next;     
        }
    }
    void peek(){
        if(front==null) System.out.println("Queue is empty");
        else{
            System.out.println(front.data);
        }
    }
    boolean isempty(){
        return (front==null);
    }
    void display(){
        if(front==null) System.out.println("Queue is empty");
        else{
            Node t=front;
            while(t!=rear){
                System.out.println(t.data);
                t=t.next;
            }
            System.out.println(t.data);
        }
        
    }
}
public class DSA9 {
    public static void main(String[] args) {
        Circularqueue c=new Circularqueue();
        c.enqueue(0);
        c.enqueue(2);
        c.enqueue(4);
        c.peek();
        c.dequeue();
        c.dequeue();
        c.dequeue();
        c.display();
        System.out.println(c.isempty());
        
    }
}
