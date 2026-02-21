import java.util.Scanner;
public class reversestring {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        String str=scan.nextLine();
        String rev ="";
        for(int i=str.length()-1;i>=0;i--){
            rev+=str.charAt(i);
        }
        System.out.println(rev);
        for(int i=str.length()-1;i>=0;i--){
            char c=str.charAt(i);
            System.out.print(c);
        }
    }
}
