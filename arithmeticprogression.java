import java.util.Scanner;
public class arithmeticprogression {
     public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int size=scan.nextInt();
        int arr[]=new int[size];
        int count=0;
        for(int i=0;i<size;i++){
            arr[i]=scan.nextInt();
        }
        int diff=arr[0]-arr[1];
        for(int i=1;i<size;i++){
            if(diff!=arr[i-1]-arr[i]){
                count++;
                
            }

        }
        if ( count < 0)
        {
            System.out.println("Not an arithmetic progression");
        }
        else{
            System.out.println("Arithmetic progression");
        }

    }
}