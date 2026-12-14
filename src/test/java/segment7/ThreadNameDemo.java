package segment7;

public class ThreadNameDemo {
    public static void main(String[] args) {
        // 获取主线程
        Thread mainThread = Thread.currentThread();
        System.out.println("主线程名称：" + mainThread.getName());

        // 创建并命名子线程
        Thread thread1 = new Thread(() -> {
            System.out.println("子线程1名称：" + Thread.currentThread().getName());
        });
        thread1.setName("线程-写代码");
        thread1.start();

        // 创建子线程并在构造器中命名
        Thread thread2 = new Thread(() -> {
            System.out.println("子线程2名称：" + Thread.currentThread().getName());
        }, "线程-测试代码");
        thread2.start();
    }
}
