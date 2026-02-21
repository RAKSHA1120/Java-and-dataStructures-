import java.util.Scanner;
public class maxindiagonal {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int size=scan.nextInt();
        int arr[][]=new int[size][size];
        int max1=0;
        int max2=0;
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                arr[i][j]=scan.nextInt();
            }
        }
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                if(i==j){
                    if(max1<arr[i][j]){
                max1=arr[i][j];
                }
            }
            }
        }
        System.out.println("Maximum number in the left to right diagonal of the array:"+max1);
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                if((i+j)==(size-1)){
                    if(max2<arr[i][j]){
                max2=arr[i][j];
                }
            }
            }
        }
        System.out.println("Maximum number in the right to left diagonal of the array:"+max2);
    }
}