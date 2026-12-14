package segment11.part4;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class StandardInputDemo {
    public static void main(String[] args) {
        System.out.println("请输入内容，输入'exit'退出：");

        try (
                // 给系统耳朵戴上"翻译耳麦"（字节流转字符流）
                BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))
        ) {
            String input;
            while (true) {
                input = reader.readLine(); // 系统开始"听"键盘输入
                if ("exit".equals(input)) {
                    System.out.println("系统已退出监听");
                    break;
                }
                System.out.println("系统听到：" + input);
            }
        } catch (IOException e) {
            System.out.println("监听出错：" + e.getMessage());
        }
    }

}
