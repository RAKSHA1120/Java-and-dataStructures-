import java.util.Scanner;
class Demo{
    int var;
    boolean b;
    String str;
    Demo(int a,boolean b1,String s){
        var=a;
        b=b1;
        str=s;
        System.out.println(a+" "+b1+" "+s);
    }
    void method(){
        System.out.println(var+" "+b+" "+str);
    }
}
public class constructor {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        boolean b=sc.nextBoolean();
        sc.nextLine();
        String c=sc.nextLine();
        Demo d=new Demo(a,b,c);
        d.method();

    }
}
