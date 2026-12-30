//2026.01.12
import java.io.*;
//맥이라서 안 나옴
public class FileReaderEx {
    public static void main(String[] args) {
        FileReader fin = null;
        try{
            fin=new FileReader("c:\\macbook\\system.inl");
            int c;
            while ((c=fin.read())!=-1){
                System.out.println((char) c);
            }
            fin.close();
        }
        catch (IOException e){
            System.out.println("입출력 오류");
        }
    }
}
