import java.util.Scanner;
public class arraypalindromeinmethods {
     class odd{
        static void oddoreven(int size,int[] arr){
        boolean bool=false;
        for(int i=0;i<size/2;i++){
            if(arr[i]!=arr[size-1-i]){
                bool=false;
            }
            else{
                bool=true;
            }            
        }    
        if(bool){        
        System.out.println("Palindrome");
        }
        else{
            System.out.println("Not Palindrome");
        }
    }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();
        int[] arr=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        odd.oddoreven(size,arr);
    }
}

