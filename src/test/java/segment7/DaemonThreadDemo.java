package segment7;

public class DaemonThreadDemo {
    public static void main(String[] args) {
        // 创建守护线程
        Thread daemonThread = new Thread(() -> {
            while (true) {
                try {
                    System.out.println("守护线程正在运行...");
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        // 设置为守护线程
        daemonThread.setDaemon(true);

        // 启动守护线程
        daemonThread.start();

        // 主线程作为非守护线程，运行一段时间后退出
        try {
            System.out.println("主线程开始运行...");
            Thread.sleep(3000);
            System.out.println("主线程运行结束，退出！");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
