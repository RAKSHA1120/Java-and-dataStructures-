import java.util.Scanner;
public class converttopositive {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter the number:");
        int a=scan.nextInt();
        if(a<0){
            int b=-(a);
            System.out.println(b);
        }
        else{
            System.out.println(a);
        }
    }    
}
