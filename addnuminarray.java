import java.util.Scanner;
public class addnuminarray {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter size of the array:");
        int size=scan.nextInt();
        int arr[]=new int[size];
        int sum=0;
        for(int i=0;i<size;i++){
            System.out.println("Enter value for the array:");
            arr[i]=scan.nextInt();
            sum+=arr[i];
        }
        System.out.println("Sum of numbers in array:"+sum);

    }
}
