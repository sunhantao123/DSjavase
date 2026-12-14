package segment7;

public class ThreadInheritanceDemo {
    public static void main(String[] args) {
    System.out.println("主线程：程序员开始工作...");

    // 创建两个线程对象
    CodeWriter writer = new CodeWriter();
    CodeTester tester = new CodeTester();

    // 启动线程
    writer.start();
    tester.start();

    // 主线程可以继续做其他事情
    System.out.println("主线程：程序员去泡咖啡...");
    try {
        Thread.sleep(1000);
        System.out.println("主线程：咖啡泡好了！");
    } catch (InterruptedException e) {
        e.printStackTrace();
    }

    // 等待两个子线程完成
    try {
        writer.join(); // 等待写代码线程完成
        tester.join(2000); // 等待测试代码线程完成
    } catch (InterruptedException e) {
        e.printStackTrace();
    }

    System.out.println("主线程：程序员完成所有工作，回家睡觉！");
}
}
