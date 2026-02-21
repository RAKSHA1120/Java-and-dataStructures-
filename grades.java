import java.util.Scanner;
public class grades {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter the marks:");
        int a=scan.nextInt();
        if(a>=90){
            System.out.println("A grade");
        }
        else if(a>=80){
            System.out.println("B grade");
        }
        else if(a>=70){
            System.out.println("C grade");
        }
        else if(a>=60){
            System.out.println("D grade");
        }
        else if(a>=50){
            System.out.println("E grade");
        }
        else{
            System.out.println("Fail");
        }
    }
}