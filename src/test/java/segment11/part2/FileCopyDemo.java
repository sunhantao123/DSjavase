package segment11.part2;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class FileCopyDemo {
    public static void main(String[] args) {
        try (
                // 输入流：从源文件读取数据
                FileInputStream fis = new FileInputStream("source.jpg");
                // 输出流：将数据写入目标文件
                FileOutputStream fos = new FileOutputStream("target.jpg")
        ) {
            byte[] buffer = new byte[1024];
            int length;
            while ((length = fis.read(buffer)) != -1) {
                fos.write(buffer, 0, length);
            }
            System.out.println("文件复制成功");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
