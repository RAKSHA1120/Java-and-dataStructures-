import java.util.Scanner;
public class lasttheposofzero {
    public static void main(String[] args) {
    Scanner scan=new Scanner(System.in);
    int size=scan.nextInt();
    int[] arr=new int[size];
    for(int i=0;i<size;i++){
        arr[i]=scan.nextInt();
        if(arr[i]!=0){
            System.out.print(arr[i]);
        }
    }
     for(int i=0;i<size;i++){
        if(arr[i]==0){
            System.out.print(arr[i]);
        }
     }
}
}
