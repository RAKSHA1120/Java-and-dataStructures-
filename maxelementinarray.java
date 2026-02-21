import java.util.Scanner;
public class maxelementinarray {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter size of the array:");
        int size=scan.nextInt();
        int arr[]=new int[size];
        int max=0;
        for(int i=1;i<size;i++){
            arr[i]=scan.nextInt(); 
            if(max<arr[i]){
                max=arr[i];
            }
        }
        System.out.println("Maximum number in the array is:"+max);
    } 
}
