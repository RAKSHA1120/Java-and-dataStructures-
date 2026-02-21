class Stackusingarray{
    int n;
    int a[];
    int top;
    Stackusingarray(int size){
        n=size;
        a=new int[n];
        top=-1;
    }
    void push(int element){
        if(top==n-1) System.out.println("Stack overflow");
        else{
            a[++top]=element;
        }
    }
    void pop(){
        if(top==-1) System.out.print("Stack underflow");
        else{
            top--;
        }
    }
    void display(){
        if(top==-1) System.out.println("Stack underflow");
        else{
            for(int i=top;i>=0;i--){
                System.out.println("|_"+a[i]+"_|");
            }
        }
    }
    void peek(){
       if(top==-1) System.out.println("Stack underflow");
       else{
        System.out.println(a[top]);
       }
    }
    boolean isempty(){
        return (top==-1);
    }
    boolean isfull(){
        return (top==n-1);
    }
}
public class DSA4 {
    public static void main(String[] args) {
        Stackusingarray s=new Stackusingarray(5);
        s.push(2);
        s.push(4);
        s.push(6);
        s.pop();
        s.display();
        s.peek();
        System.out.println(s.isempty());
        System.out.println(s.isfull());

    }
}
