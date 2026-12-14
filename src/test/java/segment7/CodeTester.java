package segment7;

public class CodeTester extends Thread{
    @Override
    public void run() {
        System.out.println("测试代码线程开始工作...");
        try {
            for (int i = 1; i <= 3; i++) {
                System.out.println("正在测试第" + i + "个功能...");
                Thread.sleep(700); // 模拟测试需要时间
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("测试代码线程完成工作！");
    }
}
