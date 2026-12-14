package segment7;

public class CodeTesterTask implements Runnable{
    @Override
    public void run(){
        System.out.println("测试代码任务开始执行...");
        try {
            for (int i = 1; i <= 3; i++) {
                System.out.println("正在测试第" + i + "个功能...");
                Thread.sleep(700); // 模拟测试需要时间
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("测试代码任务完成！");
    }
    }

