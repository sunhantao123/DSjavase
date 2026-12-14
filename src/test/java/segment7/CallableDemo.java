package segment7;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

public class CallableDemo {
    public static void main(String[] args) throws Exception{
        Callable<Integer> callable=new SumCalculator(100);
        FutureTask<Integer> futureTask= new FutureTask<>(callable);
        Thread thread=new Thread(futureTask,"计算线程");
        thread.start();
        System.out.println("主线程继续执行其他任务...");
        Thread.sleep(100); // 模拟主线程工作
        //等到计算线程执行完毕之后才能继续主线程往下执行，确保能得到返回结果
        thread.join();
        // 6. 获取计算结果（会阻塞直到任务完成）
        if (futureTask.isDone()) { // 检查任务是否完成
            Integer result = futureTask.get(); // 获取返回值
            System.out.println("1到100的和是：" + result);
        } else {
            System.out.println("计算还在进行中...");
        }
    }

    }

