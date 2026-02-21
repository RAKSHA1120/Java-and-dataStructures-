import java.util.*;
public class Linearsearch {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        /*System.out.print("Enter size of an array:");
        int n=sc.nextInt();
        System.out.print("Enter an element to search:");
        int key=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        boolean bool=false;
        for(int i=0;i<n;i++){
            if(arr[i]==key){
                System.out.println("Element found at:"+(i+1));
                bool=true;
                break;
            }
        }
        if(!bool) System.out.println("Element not found");*/
        String str=sc.nextLine().toLowerCase();
        char key=sc.next().charAt(0);
        boolean bool=false;
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)==key){
                bool=true;
                System.out.println("Element found at:"+(i+1));
                break;
            }
        }
        if(!bool) System.out.println("Element not found");
    }
}