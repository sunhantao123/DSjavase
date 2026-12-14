package segment7;

public class YieldDemo {
    public static void main(String[] args) {
        // 创建两个线程
        Thread thread1 = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                System.out.println("线程1执行：" + i);
                if (i == 2) {
                    System.out.println("线程1让步...");
                    Thread.yield(); // 线程1让步
                }
            }
        });

        Thread thread2 = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                System.out.println("线程2执行：" + i);
                if (i == 2) {
                    System.out.println("线程2让步...");
                    Thread.yield(); // 线程2让步
                }
            }
        });

        // 启动线程
        thread1.start();
        thread2.start();
    }
}
