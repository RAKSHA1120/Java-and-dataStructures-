class Queueusingarray{
    int n;
    int a[];
    int front,rear;
    Queueusingarray(int size) {
        n=size;
        a=new int[n];
        front=0;
        rear=-1;
    }
    void enqueue(int element){
        if(rear==n-1) System.out.println("Queue is full");
       
        else{
            a[++rear]=element;
        }
    }
    void dequeue(){
        if(front>rear) System.out.println("Queue is empty");
        else{
            front++;
        }
    }
    void peek(){
        if(front>rear) System.out.println("Queue is empty");
        else{
            System.out.println(a[front]);
        }
    }
    void display(){
        if(front>rear) System.out.println("Queue is empty");
        else{
            for(int i=front;i<=rear;i++){
                System.out.println(a[i]);
            }
        }
    } 
    boolean isempty(){
        return (front>rear);
    }
    boolean isfull(){
        return (rear==n-1);
    }
}   
public class DSA7 {
    public static void main(String[] args) {
        Queueusingarray q=new Queueusingarray(5);
        /*q.enqueue(2);
        q.enqueue(4);
        q.enqueue(6);
        q.enqueue(7);
        q.enqueue(8);
        q.dequeue();
        q.peek();
        q.display();*/
        System.out.println(q.isempty());
        System.out.println(q.isfull());
    }
}
