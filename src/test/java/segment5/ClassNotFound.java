package segment5;

public class ClassNotFound {
    public static void main(String[] args) {
        try {
            Class.forName("com.example.NotFoundClass");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
