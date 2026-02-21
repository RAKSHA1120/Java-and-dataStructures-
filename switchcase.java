import java.util.Scanner;
public class switchcase {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        char a=scan.next().charAt(0);
        char b=Character.toLowerCase(a);
        switch (b) {
            case 'a':
                System.out.println(a+" is Vowel");
                break;
            case 'e':
                System.out.println(a+" is Vowel");
                break;
            case 'i':
                System.out.println(a+" is Vowel");
                break;
            case 'o':
                System.out.println(a+" is Vowel");
                break;
            case 'u':
                System.out.println(a+" is Vowel");
                break;
            default:
                System.out.println(a+" is Consonant");
        }
    }
}