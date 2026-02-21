import java.util.Scanner;
public class sumofdigits {
      public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int a=scan.nextInt();
        int sum=0;
        while(a!=0){
            int rem=a%10;
            sum+=rem;
            a/=10;
        }
        System.out.println(sum);
    }
}
