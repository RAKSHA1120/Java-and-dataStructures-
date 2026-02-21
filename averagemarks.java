import java.util.Scanner;
public class averagemarks {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int a=scan.nextInt(),b=scan.nextInt(),c=scan.nextInt(),d=scan.nextInt(),e=scan.nextInt();
        int total=a+b+c+d+e;
        int average=total/5;
        System.out.println("Average:"+average);

    }
}
