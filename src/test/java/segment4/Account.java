package segment4;

public class Account {
    private String owner; // 账户名
    private double balance; // 余额
    private double creditLimit; // 信用额度

    // 构造器1：仅账户名
    public Account(String owner) {
        this.owner = owner;
        this.balance = 0.0;
        this.creditLimit = 1000.0;
    }

    // 构造器2：账户名+初始余额
    public Account(String owner, double balance) {
        this(owner); // 调用构造器1
        this.balance = balance;
    }

    // 构造器3：账户名+初始余额+信用额度
    public Account(String owner, double balance, double creditLimit) {
        this(owner, balance); // 调用构造器2
        this.creditLimit = creditLimit;
    }

    // 存款方法
    public segment4.Account deposit(double amount) {
        this.balance += amount;
        System.out.println("存款成功，当前余额：" + this.balance);
        return this; // 支持链式调用
    }

    // 取款方法
    public segment4.Account withdraw(double amount) {
        if (this.balance >= amount) {
            this.balance -= amount;
            System.out.println("取款成功，当前余额：" + this.balance);
        } else {
            System.out.println("余额不足！");
        }
        return this;
    }

    // 显示账户信息
    public void showInfo() {
        System.out.printf("账户名：%s，余额：%.2f，信用额度：%.2f\n",
                this.owner, this.balance, this.creditLimit);
    }
}

