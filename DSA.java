class Singlylinkedlist{
    class Node{
       int data;
       Node next;
       Node(int d){
        data=d;
        next=null;
       } 
    }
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
        }
       }
       void insertatbegin(int d){
         Node n=new Node(d);
         if(head==null) head=n;
         else{
            n.next=head;
            head=n;
         }
       }
       void insertatpos(int d,int pos){
        Node n=new Node(d);
        if(head==null) head=n;
        else if(pos==1) insertatbegin(d);
        else{
            Node t=head;
            for(int i=1;i<pos-1;i++){
                    t=t.next;
                }
                n.next=t.next;
                t.next=n;
            }
        }
        void deleteatbegin(){
            if(head==null) System.out.println("List is empty");
            else{
            head=head.next;
            }
        }
       void deleteatend(){
        Node t=head;
        if(head==null) System.out.println("List is empty");
        else if(head.next==null) head=null;
        else{
        while(t.next.next!=null){
            t=t.next;
        }
        t.next=null;
       }
    }
    void deleteatpos(int pos){
        Node t=head;
        for(int i=1;i<pos-1;i++){
            t=t.next;
        }
        t.next=t.next.next;    
    }
       void display(){
        if(head==null) System.out.print("List is empty");
        else{
            Node t=head;
            while(t!=null){
                System.out.print(t.data+"->");
                t=t.next;
            }
            System.out.println("null");
        }
       }
       void search(int target){
        Node t=head;
        boolean bool=false;
        int pos=1;
        while(t!=null){ 
            if(target==t.data){
                bool=true;
                System.out.println("The target found at the position "+pos);
                break;
            }
            pos++;
            t=t.next;  
        }
        if(!bool) System.out.println("Element is not found");
       }
    }
public class DSA {
    public static void main(String[] args) {
        Singlylinkedlist s=new Singlylinkedlist();
        s.insertatend(20);
        s.insertatend(30);
        s.insertatend(40);
        s.insertatbegin(10);
        s.insertatpos(15,4);
        s.insertatend(50);
        s.display();
        s.deleteatpos(3);
        s.deleteatbegin();
        s.deleteatend();
        s.display();
        s.search(3);
    }
}
