package segment5;

import java.util.Optional;

public class WrapperClassDemo {public static void main(String[] args) {
    // 1. 基本类型与包装类转换（自动装箱/拆箱）
    int num = 100;
    Integer integer = num; // 自动装箱
    int num2 = integer; // 自动拆箱

    // 2. 字符串转数值（大数据日志解析核心）
    String numStr = "1000";
    int parseInt = Integer.parseInt(numStr); // 字符串转int
    long parseLong = Long.parseLong("123456789"); // 字符串转long
    double parseDouble = Double.parseDouble("3.1415926"); // 字符串转double
    System.out.println("字符串转int：" + parseInt);

    // 3. 数值转字符串
    String str1 = Integer.toString(100);
    String str2 = String.valueOf(100);
    System.out.println("int转字符串：" + str1);

    // 4. 数值范围判断（大数据数据校验）
    int age = 150;
    if (age < 0 || age > 120) {
        System.out.println("年龄超出合理范围");
    }
    // 包装类提供的范围常量
    System.out.println("int最大值：" + Integer.MAX_VALUE);
    System.out.println("int最小值：" + Integer.MIN_VALUE);
    System.out.println("long最大值：" + Long.MAX_VALUE);

    // 5. 进制转换（大数据进制处理）
    String binary = Integer.toBinaryString(10); // 二进制：1010
    String hex = Integer.toHexString(10); // 十六进制：a
    System.out.println("10的二进制：" + binary);
    System.out.println("10的十六进制：" + hex);

    // 6. 空值处理（大数据避免空指针）
    Integer nullInt = null;
    int safeInt = nullInt != null ? nullInt : 0; // 空值默认0
    // JDK8+：Optional处理
    int optionalInt = Optional.ofNullable(nullInt).orElse(0);
    System.out.println("空值处理后：" + optionalInt);
}

}
