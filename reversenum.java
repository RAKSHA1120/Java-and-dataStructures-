
import java.util.Scanner;

public class reversenum {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int a=scan.nextInt();
        int rev=0;
        while(a!=0){
            int rem=a%10;
            rev=rev*10+rem;
            a=a/10;
        }
        System.out.println(rev);
    }
}
