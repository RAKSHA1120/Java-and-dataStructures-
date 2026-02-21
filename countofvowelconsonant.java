import java.util.Scanner;
public class countofvowelconsonant {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine().toLowerCase();
        int vowelcount=0;
        int consonantcount=0;
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)>='a' && str.charAt(i)<='z'){
            if(str.charAt(i)=='a'||str.charAt(i)=='e'||str.charAt(i)=='i'||str.charAt(i)=='0'||str.charAt(i)=='u'){
                vowelcount++;
            }
            else{
                consonantcount++;
            }
        }
    }
        System.out.println("Vowels count:"+vowelcount);
        System.out.println("Cosonants count:"+consonantcount);
    }
}
