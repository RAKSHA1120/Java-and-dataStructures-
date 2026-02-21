import java.util.Scanner;
public class minin2darray {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int size=scan.nextInt();
        int arr[][]=new int[size][size];
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                arr[i][j]=scan.nextInt();
            }
        }
        int min=arr[0][0];
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                if(i==j){
                    if(min>arr[i][j]){
                min=arr[i][j];
                }
            }
            }
        }
        System.out.println("Minimum number in the array:"+min);
    }
}
