
import java.util.Scanner;

public class circle {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        float pi=3.14f;
        int r=scan.nextInt();
        float Area=pi*(r*r);
        float Perimeter=2*pi*r;
        System.out.println("Area of Circle:"+Area);
        System.out.println("Perimeter of Circle:"+Perimeter);

    }
}
