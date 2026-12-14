package segment5;

public class StringDemo {
    public static void main(String[] args) {
        String log="2025-11-05 19:30:00|user001|click|product007";


        // 1. 分割字符串（日志解析核心）
        String[] logParts = log.split("\\|"); // 按|分割（转义）
        System.out.println("日志时间：" + logParts[0]);
        System.out.println("用户ID：" + logParts[1]);
        System.out.println("行为类型：" + logParts[2]);
        System.out.println("商品ID：" + logParts[3]);

        // 2. 字符串截取（提取关键信息）
        String date = log.substring(0, 10); // 截取日期：2025-11-05
        System.out.println("日期：" + date);

        // 3. 字符串替换（数据清洗）
        String cleanLog = log.replace("|", ","); // 替换分隔符
        System.out.println("清洗后日志：" + cleanLog);

        // 4. 包含判断（过滤日志）
        boolean isClick = log.contains("click");
        System.out.println("是否点击日志：" + isClick);

        // 5. 去除空格（数据清洗）
        String dirtyStr = "  product007  ";
        String cleanStr = dirtyStr.trim(); // JDK8+：strip()支持全角空格
        System.out.println("去除空格后：" + cleanStr);

        // 6. 大小写转换（统一格式）
        String upperLog = log.toUpperCase();
        System.out.println("大写日志：" + upperLog);

        // 7. 空值判断（大数据数据校验）
        String emptyStr = "";
        System.out.println("是否为空：" + emptyStr.isEmpty());
        System.out.println("是否为空白：" + emptyStr.trim().isEmpty()); // JDK11+：包含空格也返回true

        // 8. 字符串拼接（低效，仅演示）
        String concatStr = log.concat("|success");
        System.out.println("拼接后：" + concatStr);
    }
}

