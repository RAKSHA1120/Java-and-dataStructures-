import java.util.Scanner;
public class arrayoddevencount {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int size=scan.nextInt();
        int arr[]=new int[size];
        int evencount=0;
        int oddcount=0;
        for(int i=0;i<size;i++){
            arr[i]=scan.nextInt();
            if(arr[i]%2==0){
                evencount+=1;
               
            }
            else{
                oddcount+=1;
                
            }
        }
         System.out.println("Count of even num:"+evencount);
         System.out.println("Count of odd num:"+oddcount);
    }
    
}
