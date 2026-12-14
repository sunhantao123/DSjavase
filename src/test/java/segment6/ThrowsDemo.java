package segment6;

import java.io.FileInputStream;
import java.io.IOException;


public class ThrowsDemo {
    public static void main(String[] args) {
        try {
            // 调用声明抛出异常的方法，必须处理异常
            readFile("data.txt");
        } catch (IOException e) {
            System.err.println("读取文件失败：" + e.getMessage());
            e.printStackTrace();
        }
    }


    public static void readFile(String fileName) throws IOException {
        FileInputStream fis = new FileInputStream(fileName);
        int data;
        while ((data = fis.read()) != -1) {
            System.out.print((char) data);
        }
        fis.close();
    }
}
