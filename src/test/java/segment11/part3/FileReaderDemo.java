package segment11.part3;

import java.io.FileReader;
import java.io.IOException;

public class FileReaderDemo {
    public static void main(String[] args) {

        FileReader fr= null;
        try{
            fr=new FileReader("D:/data/test.txt");
            char[] buffer=new char[1024];
            int len;
            System.out.println("开始读取文件内容");
            while ((len = fr.read(buffer)) !=-1){
                String content=new String(buffer,0,len);
                System.out.println("content");

            }
        }catch (IOException e){
            System.out.println("文件读取错误"+e.getMessage());

        }finally {
            if (fr!=null){
                try {
                    fr.close();
                } catch (IOException e) {
                    System.out.println("e.getMessage");
                }
                System.out.println("文件关闭");
            }
        }
    }

}
