package segment11.part3;

import java.io.FileWriter;
import java.io.IOException;

public class FileWriterDemo {

    public static void main(String[] args) {


    FileWriter fw = null;
        try {
        // 创建文件写入流（发件员），第二个参数true表示追加模式
        fw = new FileWriter("D:/data/output.txt", true);

        // 准备要发送的包裹（数据）
        String content = "Hello, Java IO!\n这是通过FileWriter写入的内容。";

        // 打包并发送（写入文件）
        fw.write(content);
        System.out.println("文件写入成功");
    } catch (IOException e) {
        System.out.println("写入文件出错：" + e.getMessage());
    } finally {
        // 关闭流（确认发送）
        if (fw != null) {
            try {
                fw.close();
            } catch (IOException e) {
                System.out.println("关闭流出错：" + e.getMessage());
            }
        }
    }
}
}
