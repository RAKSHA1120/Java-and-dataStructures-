class Node{
    int data;
    Node next;
    Node(int d){
        data=d;
        next=null;
    }
}
class Singlecircularlinkedlist{
    Node last;
    void insertatend(int d){
        Node n=new Node(d);
        if(last==null){
            last=n;
            n.next=last;
        }
        else{
            n.next=last.next;
            last.next=n;
            last=n;
        }
    }
    void insertatbegin(int d){
        Node n=new Node(d);
        if(last==null) {
            last=n; 
            n.next=last;
        }
        else{
            n.next=last.next;
            last.next=n;
        }
    }
    void insertatpos(int d,int pos){
        Node n=new Node(d);
        if(last==null){
            last=n;
            n.next=last;
        }
        else if(pos==1) insertatbegin(d);
        else{
            Node t=last.next;
            for(int i=1;i<pos-1;i++){
                t=t.next;
            }
            if(t==last) insertatend(d);
            else{
            n.next=t.next;
            t.next=n;
            }
        }

    }
    void deleteatbegin(){
        if(last==null) System.out.println("List is empty");
        else if(last.next==last) last=null;
        else{
            last.next=last.next.next;
        }
    }
    void deleteatend(){
        if(last==null) System.out.println("List is empty");
        else if(last.next==last) last=null;
        else{
            Node t=last.next;
            while(t.next!=last){
                t=t.next;
            }
            t.next=last.next;
            last=t;
        }
    }
    void deleteatpos(int pos){
        Node t=last.next;
        if(pos==1) deleteatbegin();
        else if(last.next==last) last=null;
        else{
        for(int i=1;i<pos-1;i++){
            t=t.next;
        }
        if(t.next==last) deleteatend();
        else{
        t.next=t.next.next;
        }
    }
    }
    void display(){
        if(last==null) System.out.println("List is empty");
        else{
            Node t=last.next;
            while(t!=last){
                System.out.print(t.data+"->");
                t=t.next;
            }
            System.out.println(t.data);
        }
    }
    void search(int target){
        Node t=last.next;
        boolean bool=false;
        int pos=1;
        if(t==last) System.out.print("The target found at the position:1");
        else{
        while(t!=last){ 
            if(t.data==target){
               bool=true;
                System.out.println("The target found at the position "+pos);
                break;
            }
            pos++;
            t=t.next;  
        }
        if(!bool) System.out.println("Element not found");
       }
    }
}
public class DSA3 {
    public static void main(String[] args) {
        Singlecircularlinkedlist sc=new Singlecircularlinkedlist();
        sc.insertatend(2);
        sc.insertatend(4);
        sc.insertatbegin(1);
        sc.insertatpos(3,3);
        //sc.display();
        sc.deleteatbegin();
        //sc.display();
        sc.deleteatend();
        sc.deleteatpos(4);
        sc.display();
        sc.search(2);
    }
}
