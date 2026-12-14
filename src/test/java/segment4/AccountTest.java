package segment4;

// 使用示例
public class AccountTest {
    public static void main(String[] args) {
        // 使用构造器3创建账户
        Account account = new Account("李四", 5000.0, 5000.0);

        // 链式调用存款和取款方法
        account.deposit(2000.0).withdraw(3000.0);

        // 显示账户信息
        account.showInfo();
        // 输出：
        // 存款成功，当前余额：7000.0
        // 取款成功，当前余额：4000.0
        // 账户名：李四，余额：4000.00，信用额度：5000.00
    }
}
