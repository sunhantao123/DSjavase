package segment8;

public class SeasonTest {
    public static void main(String[] args) {
        // 使用枚举实例
        Season spring = Season.SPRING;
        Season summer = Season.SUMMER;

        System.out.println(spring); // 春天 - 春暖花开
        System.out.println(summer); // 夏天 - 夏日炎炎

        // 尝试创建新季节（会失败，因为构造器私有）
        Season invalid = new Season("第六季", "未知"); // 编译错误
    }
}
