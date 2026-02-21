import java.util.Scanner;
public class returnposofnum {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        boolean bool=false;
        System.out.println("Enter size of the array:");
        int size=scan.nextInt();
        int arr[]=new int[size];
        System.out.println("Enter the element to search:");
        int key=scan.nextInt();
        for(int i=0;i<size;i++){
            arr[i]=scan.nextInt();
        }
        for(int i=0;i<size;i++){
            if(key==arr[i]){
                bool=true;
                System.out.println(i+1);
            }
        }
        if(!(bool)){
            System.out.println("-1");
        }
      
    }
}