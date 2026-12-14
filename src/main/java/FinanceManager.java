import java.util.Scanner;

/**
 * 变量应用实战：个人财务管理系统
 *
 * 编译：javac -encoding UTF-8 FinanceManager.java
 * 运行：java -cp . FinanceManager
 *
 * 设计要点（避免精度丢失与溢出）：
 *   1. 金额一律用 long，单位「分」；不用 double（有精度误差），不用 int（容易溢出）。
 *      int  上限约 21.47 亿分 = 2147 万元，几笔大额累加或乘算就可能越界；
 *      long 上限约 9.22e18 分 = 9.2e16 元，个人财务场景绝无溢出可能。
 *   2. 整数字面量默认是 int，写 long 常量必须带 L（如 3_000_000_000L）。
 *   3. 累加用 Math.addExact / Math.subtractExact，真溢出时抛异常，而不是悄悄变成负数。
 *   4. 比率用 double，且先强转再除，否则整数除法会截断成 0。
 */
public class FinanceManager {

    /** 常量：final 表示不可修改；100 后面的 L 不能省，否则按 int 处理 */
    private static final long CENTS_PER_YUAN = 100L;

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // ===== 1. 变量声明：不同信息选不同类型 =====
        String owner = "小张";                  // 文本        -> String
        int month = 11;                         // 月份、笔数  -> int
        long openingBalance = 5_000_000L;       // 期初存款 50000.00 元 -> long（单位：分）
        long balance = openingBalance;          // 当前余额：每记一笔流水就更新一次
        long totalIncome = 0L;                  // 本月累计收入
        long totalExpense = 0L;                 // 本月累计支出
        int recordCount = 0;                    // 流水笔数
        boolean running = true;                 // 循环开关    -> boolean

        System.out.println("========== 个人财务管理系统 ==========");
        System.out.println("户主：" + owner + "    月份：" + month + " 月");
        System.out.println("期初存款：" + yuan(openingBalance) + " 元");
        System.out.println("（金额按「元」输入，程序内部统一换算成「分」用 long 存储）");

        try {
            while (running) {
                System.out.println("\n1 记录收入   2 记录支出   0 结束并结算");
                System.out.print("请选择：");
                if (!in.hasNextInt()) {
                    System.out.println("请输入 0 / 1 / 2");
                    in.next();                  // 丢掉非法输入，避免死循环
                    continue;
                }
                int choice = in.nextInt();
                if (choice == 0) {
                    running = false;            // 更新循环变量，退出
                } else if (choice == 1 || choice == 2) {
                    long cents = readCents(in, "请输入金额（元）：");
                    if (choice == 1) {
                        // 收入：累计 + 余额增加
                        totalIncome = Math.addExact(totalIncome, cents);
                        balance = Math.addExact(balance, cents);
                    } else {
                        // 支出：累计 + 余额减少
                        totalExpense = Math.addExact(totalExpense, cents);
                        balance = Math.subtractExact(balance, cents);
                    }
                    recordCount++;
                    System.out.println((choice == 1 ? "收入 +" : "支出 -") + yuan(cents)
                            + " 元，当前余额：" + yuan(balance) + " 元");
                } else {
                    System.out.println("无效选项，请重新输入");
                }
            }
        } catch (ArithmeticException e) {
            System.out.println("\n[警告] 金额超出 long 的表示范围，实际项目应改用 BigDecimal");
            return;
        }

        // ===== 2. 结算：计算净额、核对余额、算储蓄率 =====
        long net = Math.subtractExact(totalIncome, totalExpense);
        // 必须先强转成 double，否则 long / long 是整数除法，结果会被截断成 0
        double savingRate = totalIncome == 0L ? 0.0 : (double) net / totalIncome * 100;

        System.out.println("\n========== 本月结算 ==========");
        System.out.println("流水笔数：" + recordCount);
        System.out.println("总收入　：" + yuan(totalIncome) + " 元");
        System.out.println("总支出　：" + yuan(totalExpense) + " 元");
        System.out.println("净结余　：" + yuan(net) + " 元");
        System.out.println("期初存款：" + yuan(openingBalance) + " 元");
        System.out.println("期末余额：" + yuan(balance) + " 元");
        System.out.printf("储蓄率　：%.2f%%%n", savingRate);
        System.out.println("校验：期初 + 净结余 = " + yuan(openingBalance + net)
                + " 元，与期末余额一致？" + (openingBalance + net == balance));

        showOverflowDemo();
        in.close();
    }

    /**
     * 读入「元」，立刻四舍五入换算成「分」并以 long 返回。
     * double 只在这一瞬间用于接收小数输入，绝不参与后续记账。
     */
    private static long readCents(Scanner in, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (!in.hasNextDouble()) {
                System.out.println("请输入数字，例如 12000 或 88.5");
                in.next();
                continue;
            }
            double yuan = in.nextDouble();
            if (yuan < 0 || Double.isNaN(yuan) || Double.isInfinite(yuan)) {
                System.out.println("金额必须是非负有限数");
                continue;
            }
            return Math.round(yuan * CENTS_PER_YUAN);
        }
    }

    /** 分 -> 元：全程整数运算，不经过 double，避免大数精度丢失 */
    private static String yuan(long cents) {
        long abs = cents < 0 ? -cents : cents;
        return (cents < 0 ? "-" : "") + (abs / CENTS_PER_YUAN)
                + "." + String.format("%02d", abs % CENTS_PER_YUAN);
    }

    /** 把「为什么这样选类型」跑出来看，比讲道理直观 */
    private static void showOverflowDemo() {
        System.out.println("\n---------- 数据类型与溢出对照 ----------");
        int a = 2_000_000_000;                 // 20 亿，int 上限 2,147,483,647
        int bad = a + a;                       // 溢出，结果变成负数
        long good = (long) a + a;              // 先提升为 long 再运算，结果正确
        System.out.println("int 溢出   : 2,000,000,000 + 2,000,000,000 = " + bad);
        System.out.println("long 正确  : 同上 = " + good + "（关键：先转 long 再算）");

        long withL = 3_000_000_000L;
        System.out.println("字面量带 L : " + withL + "（不加 L 会编译报错：整数字面量默认是 int）");

        double d = 0.1 + 0.2;
        System.out.println("double 陷阱: 0.1 + 0.2 = " + d + "，用它记账会算错账");

        try {
            Math.addExact(Long.MAX_VALUE, 1L);
        } catch (ArithmeticException e) {
            System.out.println("addExact   : 超出 long 上限时抛异常，而不是悄悄变负");
        }

        System.out.println("int  上限  : " + Integer.MAX_VALUE + " 分 ≈ 2147 万元");
        System.out.println("long 上限  : " + Long.MAX_VALUE + " 分 ≈ 9.2e16 元");
        System.out.println("结论：金额用 long（分）存；需要无限精度或复利运算时改用 BigDecimal。");
    }
}
