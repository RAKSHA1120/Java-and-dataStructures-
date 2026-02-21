import java.util.Scanner;

public class primenuminmethods {
    class primenum{
        static void prime(int n){
        boolean bool=true;
        if(n<=1){
            bool=false;
        }
        else{    
        for(int i=2;i<=Math.sqrt(n);i++){
            if(n%i==0){
                bool=false;
                break;
            }
            else{
                bool=true;
            }
        }
        if(bool){
            System.out.println("Prime number");
        }
        else{
            System.out.println("Not Prime number");
        }
        } 
    }
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        primenum.prime(n);
    }
}
