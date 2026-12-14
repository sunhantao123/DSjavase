package segment8;

public class ValueOfDemo {
    public static void main(String[] args) {
        // 通过名称获取枚举值
        SeasonEnum autumn = SeasonEnum.valueOf("AUTUMN");
        System.out.println(autumn + " - " + autumn.getSeasonDesc()); // 秋天 - 秋水共长天一色

        // 错误名称会抛出异常
        try {
            SeasonEnum invalid = SeasonEnum.valueOf("SUMMER2");
        } catch (IllegalArgumentException e) {
            System.out.println("错误：" + e.getMessage()); // 无SUMMER2枚举值
        }
    }
}
