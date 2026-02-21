import java.util.Scanner;
public class noofdigitsinnum {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int a=scan.nextInt();
        int digit=0;
        if(a==0){
            digit=1;
        }
        while(a!=0){
            a/=10;
            digit++;
        }
        System.out.println("No of digits in "+a+" is "+digit);
    }
}
