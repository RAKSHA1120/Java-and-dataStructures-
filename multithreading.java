class Demo extends Thread{
    public void run(){
        for(int i=0;i<5;i++){
            System.out.println("Task 1:"+i);
        }
    }
}
class Demo1 extends Thread{
    public void run(){
        for(int i=0;i<5;i++){
             System.out.println("Task 2:"+i);
        }
    }
}
public class multithreading {
    public static void main(String[] args) {
        for(int i=0;i<5;i++){
            System.out.println(i);
        }
        Demo d=new Demo();
        Demo1 d1=new Demo1();
        d.start();
        d1.start();
    }
}
