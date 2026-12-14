package segment7;

public class RunnableDemo {
    public static void main(String[] args) {
        System.out.println("主线程：程序员开始工作...");

        // 创建任务对象
        CodeWriterTask writerTask = new CodeWriterTask();
        CodeTesterTask testerTask = new CodeTesterTask();

        // 创建线程对象，并将任务传递给线程
        Thread writerThread = new Thread(writerTask);
        Thread testerThread = new Thread(testerTask);

        // 启动线程
        writerThread.start();
        testerThread.start();

        // 主线程可以继续做其他事情
        System.out.println("主线程：程序员去泡咖啡...");
        try {
            Thread.sleep(1000);
            System.out.println("主线程：咖啡泡好了！");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // 等待两个子线程完成
        try {
            writerThread.join();
            testerThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("主线程：程序员完成所有工作，回家睡觉！");
    }
}
