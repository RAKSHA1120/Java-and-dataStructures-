import java.util.Scanner;
public class leapyear {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter year:");
        int year=scan.nextInt();
        if((year%400)==0){
            System.out.println("The year "+year+" is leap year");
        }
        else if((year%100)==0){
            System.out.println("The year "+year+" is not a leap year");
        }
        else if((year%4)==0){
            System.out.println("The year "+year+" is leap year");
        }
        else{
            System.out.println("The year "+year+" is not a leap year");
        }
        if(((year%400)==0)||((year%4)==0)&&((year%100)!=0)){
            System.out.println("The year "+year+" is leap year");
        }
        else{
            System.out.println("The year "+year+" is not a leap year");
        }
    }

}
