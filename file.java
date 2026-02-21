import java.io.*;
public class file{
    public static void main(String[] args)throws IOException {
        File f=new File("C:\\Users\\raksh\\OneDrive\\Desktop\\Time Table html\\rakshafol\\ravi.txt");
        f.mkdir();
        System.out.println(f.createNewFile());
        FileWriter fi=new FileWriter(f);
       FileReader fil=new FileReader(f);
        fi.write(" I am ravi");
        fi.flush();
        fil.read();
        int a;
        while((a=fil.read())!=-1){
            System.out.print((char)a);
        }
        System.out.println();
        System.out.println(f.exists()); 
        System.out.println(f.getName());
        System.out.println(f.canExecute());
        System.out.println(f.canWrite());
        System.out.println(f.canRead());
    }
}
