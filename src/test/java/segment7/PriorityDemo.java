package segment7;

public class PriorityDemo {
    public static void main(String[] args) {
        // 创建两个线程
        Thread lowPriorityThread = new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                System.out.println("低优先级线程：" + i);
                Thread.yield(); // 让出CPU资源
            }
        });

        Thread highPriorityThread = new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                System.out.println("高优先级线程：" + i);
                Thread.yield(); // 让出CPU资源
            }
        });

        // 设置优先级
        lowPriorityThread.setPriority(Thread.MIN_PRIORITY);
        highPriorityThread.setPriority(Thread.MAX_PRIORITY);

        // 启动线程
        lowPriorityThread.start();
        highPriorityThread.start();
    }
}
