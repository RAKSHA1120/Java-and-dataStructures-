import java.util.Scanner;
/*public class recursion {
    static long fact(long d){
        if(d==0) return 1;
        else{
            return d*fact(d-1);
        }
    }
    public static void main(String[] args) {
       // System.out.println(recursion.fact(5));
       Scanner sc=new Scanner(System.in);
       long d=sc.nextInt();
       System.out.println(recursion.fact(d));
    }
}*/
/*public class recursion{
    static void rev(int d){
        if(d==0) return ;
        else{
             System.out.print(d%10);
            rev(d/10);
        }
       
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int d=sc.nextInt();
        recursion.rev(d);
    }
}*/
public class recursion{
    static int  add(int d){
        if(d==0) return 0;
        else{
             return (d%10)+add(d/10);
        }
       
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int d=sc.nextInt();
        System.out.println(recursion.add(d));
    }
}

