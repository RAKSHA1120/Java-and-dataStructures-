import java.util.Scanner;
public class forloopevenodd {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int a=scan.nextInt();
        System.out.println("Even Numbers:");
        for(int i=0;i<=a;i+=2){
            System.out.println(i);
        }
        System.out.println("Odd Numbers:");
        for(int i=1;i<=a;i+=2){
            System.out.println(i);
        }
    }
}
