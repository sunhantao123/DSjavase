package segment7;

public class Account {
    private double balance;
    private final Object lock = new Object();
    private boolean firstDepositorTurn = true;

    public Account(double initialBalance) {
        this.balance = initialBalance;
    }

    public void deposit(double amount, String depositor) {
        synchronized (lock) {
            // 不是自己的回合就等待；wait() 被唤醒后会重新检查条件
            while ((depositor.equals("储户1") && !firstDepositorTurn)
                    || (depositor.equals("储户2") && firstDepositorTurn)) {
                try {
                    lock.wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return; // 被打断时不要继续往下存钱
                }
            }

            // 轮到自己了，执行存款（必须放在 while 循环外面）
            balance += amount;
            System.out.println(depositor + "存入" + amount + "元，当前余额：" + balance);

            // 切换轮到的储户，唤醒另一个线程
            firstDepositorTurn = !firstDepositorTurn;
            lock.notifyAll();
        }
    }
}
