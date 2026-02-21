import java.util.*;
class operations{
    void add(int a,int b){
        System.out.print(a+b);
    }
    void sub(int a,int b){
        System.out.println(a-b);
    }
    void mul(int a,int b){
        System.out.println(a*b);
    }
    void div(int a,int b){
        if(b==0){
            System.out.println("Divide by zero is not possible");
        }
        else{
            System.out.println(a/b);
        }
    }
    void mod(int a,int b){
        if(b==0){
            System.out.println("Divide by zero is not possible");
        }
        else{
            System.out.println(a%b);
        }
    }

}
public class app {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        operations o=new operations();
        System.out.println("Welcome to my App");
        System.out.println("1.Addition\n2.Subtraction\n3.Multiplication\n4.Division\n5.Modulo\n6.Exit");
        System.out.println("Enter your option:");
        int option=sc.nextInt();
        System.out.println("Enter first number:");
        int a=sc.nextInt();
        System.out.println("Enter second number:");
        int b=sc.nextInt();
        System.out.println("The answer is:");
        switch(option){
            case 1:
            o.add(a, b);
            break;
            case 2:
            o.sub(a, b);
            break;
            case 3:
            o.mul(a, b);
            break;
            case 4:
            o.div(a, b);
            break;
            case 5:
            o.mod(a, b);
            break;
            case 6:
            System.out.println("");
            break;
            default:
            System.out.println("Invalid input");
        }
    }
}
