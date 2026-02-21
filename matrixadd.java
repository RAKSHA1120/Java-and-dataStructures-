import java.util.Scanner;
public class matrixadd {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int size=scan.nextInt();
        int a[][]=new int[size][size];
        int b[][]=new int[size][size];
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
            a[i][j]=scan.nextInt();
        }  
        }
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
            b[i][j]=scan.nextInt();
        }  
        }
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
            System.out.print(a[i][j]+b[i][j]+" ");
        }  
        System.out.println();
        }

    }
}
