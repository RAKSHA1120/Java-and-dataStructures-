import java.util.Scanner;
public class diagonal {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int size=scan.nextInt();
        int arr[][]=new int[size][size];
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
            arr[i][j]=scan.nextInt();
            }  
        }
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                if(i==j){
                    System.out.print(arr[i][j]);
                }
            }  
            System.out.println();
        }
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                if((i+j)==(size-1)){
                    System.out.print(arr[i][j]);
                }
            }  
            System.out.println();
        }
    }
}
