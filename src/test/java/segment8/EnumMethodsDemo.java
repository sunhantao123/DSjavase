package segment8;

public class EnumMethodsDemo {
    public static void main(String[] args) {
        // 获取所有季节枚举值
        SeasonEnum[] seasons = SeasonEnum.values();

        System.out.println("所有季节：");
        for (SeasonEnum season : seasons) {
            System.out.println(season + " - " + season.getSeasonDesc());
        }
    }
}
