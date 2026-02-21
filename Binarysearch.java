import java.util.*;
public class Binarysearch {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int key=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        boolean bool=false;
       /*  for(int i=0;i<n;i++){
            low=arr[0];
            high=arr[n-1];
            mid=(low+high)/2;
            if(arr[mid]==key){
                bool=true;
                break;
            }
            else if(arr[mid]<key){
                low=mid+1;
            }
            else if(arr[mid]>key){
                high=mid-1;
            }
        }
        if(!bool) System.out.println("Element not found");
        else{
            System.out.println("Element found");
        }*/
        int low =0;
        int high=n-1;
        while(low<=high){
            int mid=(low+high)/2;
            if(arr[mid]==key){
                System.out.println("Element found at:"+(mid+1));
                bool=true;
                break;
            }
            else if(arr[mid]<key) low=mid+1;
            else high=mid-1;
        }
        if(!bool) System.out.println("Element not found");

    }
}
