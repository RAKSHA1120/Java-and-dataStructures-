import java.util.*;
public class methods {
    class odd{
     static void oddoreven(int num){
        if((num&1)==0){
            System.out.println("Even NUmber");
        }
        else{
            System.out.println("Odd NUmber");
        }
        if((num/2)*2==num){
            System.out.println("Even NUmber");
        }
        else{
            System.out.println("Odd NUmber");
        }
    }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        odd.oddoreven(n);
    }
}
