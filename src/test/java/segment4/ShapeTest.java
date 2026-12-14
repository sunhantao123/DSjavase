package segment4;

public class ShapeTest {
    public static void main(String[] args) {
        // 创建圆柱对象
        Yuanzhu cy = new Yuanzhu("红色", 3.0, 1.0);
        System.out.println("圆柱表面积：" + cy.GetArea());
    }
}
