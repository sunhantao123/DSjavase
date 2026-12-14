package segment5;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class LocalDateTimeDemo {
    public static void main(String[] args) {
        // 1. 获取当前时间
        LocalDate today = LocalDate.now(); // 日期：2025-11-05
        LocalTime nowTime = LocalTime.now(); // 时间：19:35:20
        LocalDateTime now = LocalDateTime.now(); // 日期时间：2025-11-05T19:35:20
        System.out.println("当前日期：" + today);
        System.out.println("当前时间：" + nowTime);
        System.out.println("当前日期时间：" + now);

        // 2. 构造指定时间（大数据场景：解析日志时间）
        LocalDateTime logDateTime = LocalDateTime.of(2025, 11, 5, 19, 30, 0);
        System.out.println("日志时间：" + logDateTime);

        // 3. 日期格式化（线程安全）
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String formatStr = now.format(formatter);
        System.out.println("格式化后：" + formatStr);

        // 4. 日期解析（大数据日志解析核心）
        String logTime = "2025-11-05 19:30:00";
        LocalDateTime parseDateTime = LocalDateTime.parse(logTime, formatter);
        System.out.println("解析后：" + parseDateTime);

        // 5. 日期计算（大数据时间范围筛选）
        LocalDateTime yesterday = now.minus(1, ChronoUnit.DAYS); // 昨天
        LocalDateTime nextHour = now.plus(1, ChronoUnit.HOURS); // 1小时后
        System.out.println("昨天此时：" + yesterday.format(formatter));
        System.out.println("1小时后：" + nextHour.format(formatter));

        // 6. 时间差计算（大数据任务耗时统计）
        LocalDateTime startTime = LocalDateTime.of(2025, 11, 5, 19, 0, 0);
        LocalDateTime endTime = LocalDateTime.of(2025, 11, 5, 19, 30, 0);
        long minutes = ChronoUnit.MINUTES.between(startTime, endTime);
        System.out.println("任务耗时：" + minutes + "分钟");

        // 7. 日期比较（大数据时间筛选）
        boolean isAfter = logDateTime.isAfter(startTime);
        boolean isBefore = logDateTime.isBefore(endTime);
        System.out.println("日志时间是否在开始时间之后：" + isAfter);
        System.out.println("日志时间是否在结束时间之前：" + isBefore);
    }
}