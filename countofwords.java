import java.util.Scanner;

public class countofwords {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine().trim();
        int count=1;
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)==' '){
                count++;
            }
    }
        System.out.println("Count of words in the string:"+count);
    }
}
