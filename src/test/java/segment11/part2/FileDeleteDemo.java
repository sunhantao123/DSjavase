package segment11.part2;

import java.io.File;

public class FileDeleteDemo {

    public static boolean deleteFile(String filePath) {
        File file = new File(filePath);

// 检查文件是否存在
        if (!file.exists()) {
            System.out.println("文件不存在：" + filePath);
            return false;
        }

        // 检查是否为文件
        if (file.isDirectory()) {
            System.out.println("删除目录请使用删除目录方法");
            return false;
        }

        // 删除文件
        if (file.delete()) {
            System.out.println("文件删除成功：" + filePath);
            return true;
        } else {
            System.out.println("文件删除失败：" + filePath);
            return false;
        }

    }

    public static void main(String[] args) {
        deleteFile("D:/IOTest/dir1/dir2/test.txt");
    }
}
