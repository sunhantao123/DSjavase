package segment7;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ThreadPoolDemo {
    public static void main(String[] args) throws Exception {
        // 1. 创建线程池（固定3个线程）
        ExecutorService threadPool = Executors.newFixedThreadPool(3);
        System.out.println("线程池创建成功，准备接受任务...");

        // 2. 提交Runnable任务（无返回值）
        threadPool.execute(() -> {
            System.out.println("任务1：我是无返回值任务");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        // 3. 提交Callable任务（有返回值）
        Future<String> future = threadPool.submit(() -> {
            System.out.println("任务2：我是有返回值任务，正在计算...");
            Thread.sleep(1500);
            return "任务2的计算结果";
        });

        // 4. 主线程做其他事
        System.out.println("主线程继续处理其他工作...");
        Thread.sleep(500);

        // 5. 获取Callable任务结果
        String result = future.get();
        System.out.println("任务2返回结果：" + result);

        // 6. 关闭线程池（重要！）
        threadPool.shutdown();
        System.out.println("线程池已关闭");
    }
}
