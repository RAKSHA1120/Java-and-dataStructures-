
import java.util.Scanner;

public class studentdata{
    public static void main(String[] args) {
        Scanner scan =new Scanner(System.in);
        String name=scan.nextLine();
        String department=scan.nextLine();
        String date=scan.nextLine();
        String bloodgroup=scan.nextLine();
        int age=scan.nextInt();
        System.out.println("Name: "+name);
        System.out.println("Age: "+age);
        System.out.println("Department: "+department);
        System.out.println("Date of Birth: "+date);
        System.out.println("Blood Group: "+bloodgroup);
    }
}