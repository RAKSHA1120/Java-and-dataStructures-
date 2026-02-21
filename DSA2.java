class Node{
    int data;
    Node next,prev;
    Node(int d){
        data=d;
        next=null;
        prev=null;
    }
}
class Doublylinkedlist{
    Node head;
    void insertatend(int d){
    Node n=new Node(d);
    if(head==null) head=n;
    else{
        Node t=head;
        while(t.next!=null){
            t=t.next;
        }
        t.next=n;
        n.prev=t;
    }
    }
    void insertatbegin(int d){
        Node n=new Node(d);
        if(head==null) System.out.println("List is empty");
        else{
            n.next=head;
            head.prev=n;
            head=n;
        }
    }
    void insertatpos(int d,int pos){
        Node n=new Node(d);
        if(head==null) head=n;
        else{
            Node t=head;
            for(int i=1;i<pos-1;i++){
                t=t.next;
            }
            t.next.prev=n;
            n.next=t.next;
            t.next=n;
            n.prev=t;
        }
    }
    void deleteatbegin(){
        if(head==null) System.out.println("List is empty");
        else{
        head=head.next;
        }
    }
    void deleteatend(){
        if(head==null) System.out.println("List is empty");
        else{
            Node t=head;
            while(t.next.next!=null){
                t=t.next;
            }
            t.next=null;
        }
    }
    void deleteatpos(int pos){
        Node t=head;
        /*for(int i=1;i<pos-1;i++){
            t=t.next;
        }
        t.next=t.next.next;
        t.next.next.prev=t;  */ 
        for(int i=1;i<pos;i++){
            t=t.next;
        }
        t.prev.next=t.next;
        t.next.prev=t.prev;
    }
    void display(){
        if(head==null) System.out.println("List is empty");
        else{
            Node t=head;
            System.out.print("null<->");
            while(t!=null){
                System.out.print(t.data+"<->");
                t=t.next;
            }
            System.out.println("null");
        }
    }
    void reverse(){
        Node t=head;
        System.out.print("null<->");
        while(t.next!=null){
            t=t.next;
        }
        /*while(t.prev!=null){
            System.out.print(t.data+"<->");
            t=t.prev;
        }
        System.out.println(t.data+"<->null");*/
        while(t!=null){
            System.out.print(t.data+"<->");
            t=t.prev;
        }
        System.out.println("null");
    } 
}
public class DSA2 {
    public static void main(String[] args) {
        Doublylinkedlist d=new Doublylinkedlist();
        d.insertatend(2);
        d.insertatend(4);
        d.insertatbegin(0);
        d.insertatend(5);
        d.insertatend(6);
        d.insertatpos(3, 2);
        /*d.display();
        d.deleteatbegin();
        d.deleteatend();
        d.deleteatpos(2);*/
        d.display();
        d.reverse();
    }
}
