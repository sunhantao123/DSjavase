package segment7;

public class MultithreadedTaskDemo {
    public static void main(String[] args) {
        System.out.println("程序开始运行");

        new Thread(()->{
            for (int i = 1; i <= 10; i++)
                try {
                    System.out.println("界面线程：显示进度 " + i + "/10");
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
        }).start();
        new Thread(()->{
            System.out.println("下载线程：开始下载文件...");
            try {
                // 模拟耗时操作
                Thread.sleep(5000);
                System.out.println("下载线程：文件下载完成！");
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();


        for (int i = 1; i <= 5; i++) {
            System.out.println("主线程：处理其他任务 " + i);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("主线程：所有前台任务完成！");
    }
}

