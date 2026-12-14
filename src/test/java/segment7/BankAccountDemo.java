package segment7;

public class BankAccountDemo {
    public static void main(String[] args) {
        Account account = new Account(0);

        // 储户1线程
        Thread depositor1 = new Thread(() -> {
            for (int i = 0; i < 3; i++) {
                account.deposit(1000, "储户1");
                try {
                    Thread.sleep(100); // 模拟操作间隔
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        // 储户2线程
        Thread depositor2 = new Thread(() -> {
            for (int i = 0; i < 3; i++) {
                account.deposit(1000, "储户2");
                try {
                    Thread.sleep(100); // 模拟操作间隔
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        depositor1.start();
        depositor2.start();
    }
}
