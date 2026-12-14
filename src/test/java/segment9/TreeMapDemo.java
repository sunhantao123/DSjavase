package segment9;

import java.util.Map;
import java.util.TreeMap;

public class TreeMapDemo {
    public static void main(String[] args) {
        Map<String, Integer> scoreMap = new TreeMap<>();
        scoreMap.put("Python", 85);
        scoreMap.put("Hadoop", 92);
        scoreMap.put("Hive", 78);
        scoreMap.put("Spark", 88);
        scoreMap.put("Java", 90);

        //自然排序（按照key排序   阿拉伯数字<字母<汉字（Unicode码））
        System.out.println("成绩排名（按照姓名排序）");
        for (Map.Entry e :
                scoreMap.entrySet()) {
            System.out.println(e.getKey() + ":" + e.getValue());
        }
        Map<String, Integer> sortedByScore = new TreeMap<>((k1, k2) ->
                scoreMap.get(k2) - scoreMap.get(k1)//降序排序
        );

        sortedByScore.putAll(scoreMap);
        System.out.println("成绩排序（按分数降序）");
        for (Map.Entry e :
                sortedByScore.entrySet()) {
            System.out.println(e.getKey() + ":" + e.getValue());
        }
    }
    }
