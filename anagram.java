import java.util.Arrays;
import java.util.Scanner;
public class anagram {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        String str1=sc.nextLine().toLowerCase();
        String str2=sc.nextLine().toLowerCase();
        char[] c1=str1.toCharArray();
        Arrays.sort(c1);
        String sorted1=new String(c1);
        char[] c2=str2.toCharArray();
        Arrays.sort(c2);
        String sorted2=new String(c2);
        if(sorted1.length()==sorted2.length()){
        if(sorted1.equals(sorted2)){
            System.out.println("It is anagram");
        }
        else{
            System.out.println("It is not an anagram");
        }
    }
    else{
         System.out.println("It is not an anagram");
    }
}}
        

