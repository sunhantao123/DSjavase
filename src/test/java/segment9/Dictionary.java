package segment9;

import java.util.HashMap;
import java.util.Map;

public class Dictionary {
    public static void main(String[] args) {
        // 创建String-String的Map（单词-释义标签）
        Map<String, String> wordDict = new HashMap<>();

        // 添加单词释义
        wordDict.put("apple", "苹果");
        wordDict.put("banana", "香蕉");

        // 查询单词
        String meaning = wordDict.get("apple");
        System.out.println("apple的释义：" + meaning);

        // 错误示例：键类型错误
        // String wrong = wordDict.get(123); // 编译错误，键必须是String
    }
}
