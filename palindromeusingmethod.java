import java.util.Scanner;
public class palindromeusingmethod {
     class odd{
        static void oddoreven(int n){
        int b=n;
        int rev=0;
        while(n!=0){
            int rem=n%10;
            rev=rev*10+rem;
            n/=10;          
    }
    if(rev==b){
        System.out.println("The number is a palindrome");
    }
    else{
        System.out.println("The number is not a palindrome");
    }
    }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        odd.oddoreven(num);
    }
}
