package segment11.part2;

import java.io.File;

public class FileSearchDemo {
    public static void findFilesBySuffix(File dir, String suffix) {
        if (!dir.exists() || !dir.isDirectory()) {
            System.out.println("目录不存在或不是目录");
            return;
        }

        File[] files = dir.listFiles();
        if (files != null) {
            System.out.println("找到后缀为" + suffix + "的文件：");
            for (File file : files) {
                if (file.isFile() && file.getName().endsWith(suffix)) {
                    System.out.println(file.getAbsolutePath());
                } else if (file.isDirectory()) {
                    // 递归查找子目录
                    findFilesBySuffix(file, suffix);
                }
            }
        }
    }

    public static void main(String[] args) {
        findFilesBySuffix(new File("D:/data"), ".jpg");
    }
}
