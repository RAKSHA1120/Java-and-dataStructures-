import java.util.Scanner;
public class maxin2darray {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int size=scan.nextInt();
        int arr[][]=new int[size][size];
        int max=0;
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                arr[i][j]=scan.nextInt();
            }
        }
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                    if(max<arr[i][j]){
                max=arr[i][j];
                }
            }
            }
            System.out.println("Maximum number in the array:"+max);
        }
        
}
