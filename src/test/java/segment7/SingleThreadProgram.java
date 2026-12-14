package segment7;

public class SingleThreadProgram {
    public static void main(String[] args) {
        System.out.println("程序员开始工作...");

        // 任务1：写代码
        writeCode();

        // 任务2：测试代码
        testCode();

        // 任务3：修复Bug
        fixBug();

        // 任务4：泡咖啡
        makeCoffee();

        // 任务5：上厕所
        goToRestroom();

        System.out.println("程序员结束工作，回家睡觉！");
    }
    public static void writeCode(){
        System.out.println("正在写代码");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("代码已写完");
    }

    public static void testCode(){
        System.out.println("正在测试代码...");
        try {
            Thread.sleep(1500); // 模拟测试需要1.5秒钟
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("测试完成！");
    }
    public static void fixBug() {
        System.out.println("发现Bug，开始修复...");
        try {
            Thread.sleep(3000); // 模拟修复Bug需要3秒钟
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Bug修复完成！");
    }

    public static void makeCoffee() {
        System.out.println("开始泡咖啡...");
        try {
            Thread.sleep(1000); // 模拟泡咖啡需要1秒钟
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("咖啡泡好了！");
    }

    public static void goToRestroom() {
        System.out.println("去上厕所...");
        try {
            Thread.sleep(500); // 模拟上厕所需要0.5秒钟
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("上完厕所，神清气爽！");
    }
}
