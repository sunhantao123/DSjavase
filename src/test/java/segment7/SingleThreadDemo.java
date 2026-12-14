package segment7;

public class SingleThreadDemo {public static void main(String[] args) {
    System.out.println("开始执行单线程任务...");
    task1(); // 任务1：模拟烧开水（耗时操作）
    task2(); // 任务2：模拟拆包装
    task3(); // 任务3：模拟洗碗
    System.out.println("所有任务完成！");
}

    public static void task1() {
        try {
            System.out.println("开始烧开水...");
            Thread.sleep(2000); // 模拟耗时2秒
            System.out.println("水开了！");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static void task2() {
        System.out.println("拆泡面包装、准备调料...");
    }

    public static void task3() {
        System.out.println("洗碗...");
    }
}
