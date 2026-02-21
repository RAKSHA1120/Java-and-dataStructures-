import java.util.Scanner;
public class palindrome {
      public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int a=scan.nextInt();
        int b=a;
        int rev=0;
        while(a!=0){
            int rem=a%10;
            rev=rev*10+rem;
            a=a/10;
        }
        if(rev==b){
           System.out.println("a is palindrome number");
        }
        else{
            System.out.println("a is not palindrome number");
        }
    }
}
