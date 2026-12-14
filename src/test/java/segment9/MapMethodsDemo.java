package segment9;

import java.util.HashMap;
import java.util.Map;

public class MapMethodsDemo {
    public static void main(String[] args) {
        Map<String,String> dictionary= new HashMap<>();
        dictionary.put("apple","苹果");
        dictionary.put("banana","香蕉");
        dictionary.put("cherry","樱桃");
        System.out.println(dictionary);

        dictionary.put("apple","水果");
        System.out.println(dictionary);

        String removed = dictionary.remove("cherry");
        System.out.println("删除的释义：" + removed); // 樱桃
        System.out.println("删除后：" + dictionary);
        System.out.println(dictionary.keySet());
    }
}
