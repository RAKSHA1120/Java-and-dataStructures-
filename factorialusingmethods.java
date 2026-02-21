import java.util.Scanner;

public class factorialusingmethods {
    class odd{
        static void oddoreven(long n){
        int fact=1;
        for(int i=1;i<=n;i++){  
            fact*=i;
    }
    System.out.println("Factorial of "+n+":"+fact);
    }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        long n=sc.nextInt();
        odd.oddoreven(n);
    }
}
