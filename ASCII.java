import java.util.Scanner;
public class ASCII {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        char character=scan.next().charAt(0);
        int ASCII=character;
        System.out.println("Ascii code of "+character+" is "+ASCII);
    }
}
