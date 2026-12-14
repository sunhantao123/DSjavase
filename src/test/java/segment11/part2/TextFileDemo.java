package segment11.part2;

import java.io.*;

public class TextFileDemo {
    public static void main(String[] args) {
        try (
                BufferedReader reader = new BufferedReader(new FileReader("output"));
                BufferedWriter writer = new BufferedWriter(new FileWriter("input"))) {

            String line;
            while ((line = reader.readLine()) != null) {
                writer.write(line);
                writer.newLine(); // 写// 入换行符
                System.out.println("文本处理完成");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
