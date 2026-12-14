package segment7;

import java.util.Random;
import java.util.concurrent.*;

public class PiCalculator {
    static class PiTask implements Callable<Double> {
        private int points; // 任务负责的点数

        public PiTask(int points) {
            this.points = points;
        }

        @Override
        public Double call() {
            int inside = 0;
            Random random = new Random();

            // 随机撒点
            for (int i = 0; i < points; i++) {
                double x = random.nextDouble();
                double y = random.nextDouble();
                // 判断点是否在圆内（x² + y² ≤ 1）
                if (x * x + y * y <= 1) {
                    inside++;
                }
            }

            // 返回圆内点的比例 * 4（π≈4*inside/points）
            return 4.0 * inside / points;
        }
    }

    public static void main(String[] args) throws Exception {
        int totalPoints = 10000000; // 总点数
        int taskCount = 8; // 任务数（建议等于CPU核心数）
        int pointsPerTask = totalPoints / taskCount;

        // 创建线程池
        ExecutorService threadPool = Executors.newFixedThreadPool(taskCount);

        // 提交任务
        Future<Double>[] futures = new Future[taskCount];
        for (int i = 0; i < taskCount; i++) {
            futures[i] = threadPool.submit(new PiTask(pointsPerTask));
        }

        // 汇总结果
        double pi = 0;
        for (Future<Double> future : futures) {
            pi += future.get(); // 获取每个任务的结果
        }
        pi /= taskCount; // 求平均值

        // 关闭线程池
        threadPool.shutdown();

        // 输出结果
        System.out.println("计算的π值：" + pi);
        System.out.println("真实的π值：" + Math.PI);
        System.out.println("误差：" + Math.abs(pi - Math.PI));
    }
    }

