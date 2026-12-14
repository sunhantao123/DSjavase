package segment7;

public class IsAliveDemo {
    public static void main(String[] args) {
        Thread thread = new Thread(() -> {
            System.out.println("子线程开始执行...");
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println("子线程执行完毕！");
        });

        System.out.println("子线程是否存活：" + thread.isAlive()); // false

        thread.start();

        System.out.println("启动后子线程是否存活：" + thread.isAlive()); // true

        try {
            // 等待子线程执行一段时间
            Thread.sleep(1000);
            System.out.println("等待1秒后子线程是否存活：" + thread.isAlive()); // 可能为true或false
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        try {
            // 等待子线程完成
            thread.join();
            System.out.println("子线程完成后是否存活：" + thread.isAlive()); // false
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
