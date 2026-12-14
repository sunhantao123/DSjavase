package segment7;

public class MultiThreadDemo {
    public static void main(String[] args) {
        System.out.println("开始执行多线程任务...");

        // 创建并启动线程1：烧开水
        new Thread(() -> {
            System.out.println("线程1：开始烧开水...");
            try {
                Thread.sleep(2000);
                System.out.println("线程1：水开了！");
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();

        // 创建并启动线程2：拆包装
        new Thread(() -> {
            System.out.println("线程2：拆泡面包装、准备调料...");
        }).start();

        // 主线程：洗碗
        System.out.println("主线程：开始洗碗...");
        try {
            Thread.sleep(1000);
            System.out.println("主线程：碗洗好了！");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // 等待所有线程完成（实际开发中可能需要更复杂的同步机制）
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("所有任务完成！");

}
}