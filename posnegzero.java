import java.util.Scanner;
public class posnegzero {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int a=scan.nextInt();
        if(a<0){
            System.out.println("A is Negative number");
        }
        else if(a==0){
            System.out.println("A is zero");
        }
        else{
            System.out.println("A is Positive number");
        }
    }
}

