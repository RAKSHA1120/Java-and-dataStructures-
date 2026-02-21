class parent{
    void method1(){
        System.out.println("Hello dada");
    }
}
class child1 extends parent{
    void method2(){
        System.out.println("Hello papa");
    }
}
class child2 extends parent{
    void method3(){
        System.out.println("Hello thambi");
    }
}
public class inheritance {
    public static void main(String[] args) {
        child1 c1=new child1();
        child2 c2=new child2();
        c1.method1();
        c1.method2();
        c2.method1();
        c2.method3();
    }
}
