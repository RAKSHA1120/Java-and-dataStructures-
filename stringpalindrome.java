import java.util.Scanner;
public class stringpalindrome {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        String str=scan.nextLine();
        String rev ="";
        boolean bool = false;
        /*for(int i=str.length()-1;i>=0;i--){
            rev+=str.charAt(i);
        }
        if(rev.equalsIgnoreCase(str)){
            System.out.println("The string is a palindrome");
        }
        else{
            System.out.println("The string is not a palindrome");
        }*/
       /*for(int i=0;i<str.length()/2;i++){
            for(int j=str.length()-1;j>=str.length()/2;j--){
                    
                if(str.charAt(i)==(str.charAt(j))){
                    bool=true;
                }
                
            }
        }
        if(bool){
        System.out.println("The string is a palindrome");}*/
        for(int i=0;i<str.length()/2;i++)
        {
            if(str.charAt(i)==(str.charAt(str.length()-1))){
                System.out.println("palindrome");
            }
        }

    }
}
