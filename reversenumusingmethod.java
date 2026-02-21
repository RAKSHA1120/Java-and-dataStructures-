import java.util.*;
public class reversenumusingmethod {
    class odd{
        static void oddoreven(int n){
        int rev=0;
        while(n!=0){
            int rem=n%10;
            rev=rev*10+rem;
            n/=10;          
    }
    System.out.println("Reverse:"+rev);
    }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        odd.oddoreven(num);
    }
}
