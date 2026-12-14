package segment11.part4;

import java.io.*;
import java.io.BufferedWriter;
import java.io.InputStream;

public class EncodingConverter {
    public static void main(String[] args) {
        String sourcePath = "D:/data/gbkFile.txt";  // GBK编码文件
        String destPath = "D:/data/utf8File.txt";    // 目标UTF-8编码文件

        try {
            // 翻译官上岗：GBK解码→UTF-8编码
            convertEncoding(sourcePath, destPath, "GBK", "UTF-8");
            System.out.println("文件编码转换完成");
        } catch (IOException e) {
            System.out.println("转换出错：" + e.getMessage());
        }
    }

    /**
     * 转换文件编码
     * @param sourcePath 源文件路径
     * @param destPath 目标文件路径
     * @param sourceEncoding 源文件编码
     * @param destEncoding 目标文件编码
     */
    private static void convertEncoding(String sourcePath, String destPath,
                                        String sourceEncoding, String destEncoding) throws IOException {
        try (
                // 1. 读取GBK编码文件（外语输入）
                InputStream fis = new FileInputStream(sourcePath);
                // 2. 字节流转字符流（GBK翻译官）
                Reader isr = new InputStreamReader(fis, sourceEncoding);
                // 3. 缓冲字符输入流（提高效率）
                BufferedReader br = new BufferedReader(isr);

                // 4. 字节输出流（UTF-8外语输出）
                OutputStream fos = new FileOutputStream(destPath);
                // 5. 字符流转字节流（UTF-8翻译官）
                Writer osw = new OutputStreamWriter(fos, destEncoding);
                // 6. 缓冲字符输出流（提高效率）
                BufferedWriter bw = new BufferedWriter(osw)
        ) {
            String line;
            // 读取并转换编码
            while ((line = br.readLine()) != null) {
                bw.write(line);
                bw.newLine();
            }
            bw.flush(); // 刷新缓冲区
        }
    }
}
