import java.util.Scanner;
public class countofoddevennum {
    class odd{
        static void oddoreven(int size,int arr[]){
        int evencount=0;
        int oddcount=0;
        for(int i=0;i<size;i++){  

        if((arr[i]&1)==0){
            evencount++;
        }
        else{
            oddcount++;
        }
    }
    System.out.println("Even numbers count:"+evencount);
    System.out.println("Odd numbers count:"+oddcount);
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
