package segment11.part3;

import javax.imageio.IIOException;
import java.io.*;

public class BufferedTextCopyDemo {
    public static void main(String[] args) {
        BufferedWriter  bw = null;
        BufferedReader  br=null;

        try {
            br=new BufferedReader(new FileReader("D:/data/source.txt"));
            bw=new BufferedWriter(new FileWriter("D:/data/data.txt"));


            String line;
            while ((line= br.readLine())!=null){
                bw.write(line);
                bw.newLine();
            }
            bw.flush();
            System.out.println("打印完成");
        }catch (IOException e){
            System.out.println("复制出错：" + e.getMessage());
        }finally {
            try {
                if (bw != null) bw.close();
                if (br != null) br.close();
            } catch (IOException e) {
                System.out.println("关闭流出错：" + e.getMessage());
            }
        }

    }
}
