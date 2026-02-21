import java.util.Arrays;
import java.util.Scanner;
public class Selectionsort {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();
        int[] arr=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        
        int t;
        for(int i=0;i<size-1;i++){
            int min=i;
            for(int j=i+1;j<size;j++){
           if(arr[min]>arr[j]){
            min=j;
           }
        }
            t=arr[i];
            arr[i]=arr[min];
            arr[min]=t;
        }
        System.out.println(Arrays.toString(arr));
    }
}
