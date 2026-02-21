import java.util.Scanner;
public class operationsinswitch {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int a=scan.nextInt();
        int b=scan.nextInt(),c=scan.nextInt();
        switch (a) {
            case 1:
                System.out.println(b+c);
                break;
            case 2:
                System.out.println(b-c);
                break;
            case 3:
                System.out.println(b*c);
                break;
            case 4:
                if(c>0){
                System.out.println(b/c);
                }
                else{
                    System.out.println("Cannot divide by 0");
                }
                break;
            case 5:
                System.out.println(b%c);
                break;
            default:
                System.out.println("invalid inputs");
        }
    }    
}
