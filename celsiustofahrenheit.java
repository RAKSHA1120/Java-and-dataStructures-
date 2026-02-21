
import java.util.Scanner;

public class celsiustofahrenheit {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        float celsius=scan.nextFloat();
        float fahrenheit=(celsius*9/5)+32;
        System.err.println("Fahrenheit value for "+celsius+" is "+fahrenheit);
    }
}
