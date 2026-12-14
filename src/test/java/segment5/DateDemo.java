package segment5;

import java.text.SimpleDateFormat;
import java.util.Date;

public class DateDemo {public static void main(String[] args) throws Exception {
    // 1. 日期格式化（Date→String）
    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    Date now = new Date();
    String dateStr = sdf.format(now);
    System.out.println("当前时间：" + dateStr);

    // 2. 日期解析（String→Date）
    String logTime = "2025-11-05 19:30:00";
    Date parseDate = sdf.parse(logTime);
    System.out.println("解析后的时间戳：" + parseDate.getTime());

    // 3. 线程安全问题演示（大数据多线程场景必现）
    // 解决方案：每个线程创建独立的SimpleDateFormat，或使用ThreadLocal
    ThreadLocal<SimpleDateFormat> sdfThreadLocal = ThreadLocal.withInitial(() ->
            new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"));
    String threadSafeDate = sdfThreadLocal.get().format(now);
    System.out.println("线程安全格式化：" + threadSafeDate);
}
}
