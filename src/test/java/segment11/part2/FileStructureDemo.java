package segment11.part2;

import java.io.File;
import java.io.IOException;

public class FileStructureDemo {
    public static void main(String[] args) {
        try {
            // 注意："D/IoTest" 少了冒号，是相对路径（当前工作目录下的 D 文件夹）
            // 如果想创建在 D 盘根目录，应写成 "D:/IoTest"
            File baseDir = new File("D/IoTest");
            if (!baseDir.exists()) {
                // mkdir() 只能创建最后一级目录；父目录 D 不存在时会失败，必须用 mkdirs()
                if (baseDir.mkdirs()) {
                    System.out.println("创建基础目录：" + baseDir.getAbsolutePath());
                } else {
                    System.out.println("创建基础目录失败：" + baseDir.getAbsolutePath());
                }
            }

            File dir1 = new File(baseDir, "baseDir");
            if (!dir1.exists() && dir1.mkdirs()) {
                System.out.println("创建一级子目录：" + dir1.getAbsolutePath());
            }

            File dir2 = new File(dir1, "dir2");
            File dir3 = new File(dir1, "dir3");
            if (!dir2.exists() && dir2.mkdirs()) {
                System.out.println("创建目录：" + dir2.getAbsolutePath());
            }
            if (!dir3.exists() && dir3.mkdirs()) {
                System.out.println("创建目录：" + dir3.getAbsolutePath());
            }

            File deepDir = new File(dir3, "deepDir/subDir");
            if (!deepDir.exists() && deepDir.mkdirs()) {
                System.out.println("创建多级目录：" + deepDir.getAbsolutePath());
            }

            File file = new File(dir2, "test.txt");
            if (!file.exists()) {
                file.createNewFile();
                System.out.println("创建文件：" + file.getAbsolutePath());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
