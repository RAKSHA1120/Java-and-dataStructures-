
import java.util.Scanner;

public class oddoreven {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int a=scan.nextInt();
        if((a&1)==0){
            System.out.println("A is even");
        }
        else{
            System.out.println("A is odd");
        }
        if((a/2)*2==a){
            System.out.println("A is even");
        }
        else{
            System.out.println("A is odd");
        }
    }
}

