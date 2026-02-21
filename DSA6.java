class Node{
    int data;
    Node next;
    Node(int d){
        data=d;
        next=null;
    }
}
class Queueusinglist{
    Node front,rear;
    void enqueue(int d){
        Node n=new Node(d);
        if(front==null && rear==null) 
        {
            rear=n;
            front=n;
        }
        else{
            rear.next=n;
            rear=n;
        }
    }
    void dequeue(){
        if(front==null) System.out.println("queue is empty");
        else{
            front=front.next;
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
    void peek(){
        if(front==null) System.out.println("Queue is empty");
        else{
            System.out.println(front.data);
        }
    }
    boolean isempty(){
        return (front==null);
    }

}
public class DSA6 {
    public static void main(String[] args) {
        Queueusinglist q=new Queueusinglist();
        q.enqueue(2);
        q.enqueue(4);
        q.dequeue();
        q.dequeue();
        q.peek();
        q.display();
        System.out.println(q.isempty());
    }
}