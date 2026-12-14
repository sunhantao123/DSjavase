package segment6;

public class ExceptionPropagation {
    public static void main(String[] args) {
        try {
            method1();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    public static void method1() throws Exception{
method2();        }
    public static void method2() throws Exception {
            method3();      
        }

    public static void method3() throws Exception {
            // 制造异常
            throw new Exception("这是一个测试异常");
        }

}
