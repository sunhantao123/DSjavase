package segment9;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMapDemo {
    public static void main(String[] args) {
        Map<String,String> orderedMap= new LinkedHashMap<>();
        orderedMap.put("张三","1012453324");
        orderedMap.put("李四","1542345545");

        System.out.println("联系人顺序：");
        for (Map.Entry<String, String> entry : orderedMap.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

    }
}
