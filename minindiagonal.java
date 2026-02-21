import java.util.Scanner;
public class minindiagonal {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int size=scan.nextInt();
        int arr[][]=new int[size][size];
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                arr[i][j]=scan.nextInt();
            }
        }
        int min1=arr[0][0];
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                if(i==j){
                    if(min1>arr[i][j]){
                min1=arr[i][j];
                }
            }
            }
        }
        System.out.println("Minimum number in the left to right diagonal of the array:"+min1);
        int min2=arr[0][size-1];
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                if((i+j)==(size-1)){
                    if(min2>arr[i][j]){
                min2=arr[i][j];
                }
            }
            }
        }
        System.out.println("Minimum number in the right to left diagonal of the array:"+min2);
    }
}
