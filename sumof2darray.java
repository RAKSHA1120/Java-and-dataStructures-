import java.util.Scanner;
public class sumof2darray {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter size of the array:");
        int size=scan.nextInt();
        int arr[][]=new int[size][size];
        int sum=0;
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
            arr[i][j]=scan.nextInt();
            sum+=arr[i][j];
            }
        }
        System.out.println("Sum of numbers in array:"+sum);
    }
}
