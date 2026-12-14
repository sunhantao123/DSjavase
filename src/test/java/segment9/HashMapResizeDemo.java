package segment9;

import java.lang.reflect.Field;
import java.util.HashMap;

public class HashMapResizeDemo {
    public static void main(String[] args) {

        HashMap<String,String>map=new HashMap<>(100);
        //注意：首次没有添加任何元素容量为0
        System.out.println("初始化容量："+getCapacity(map));
        map.put("key0","value0");
        //一旦有添加元素后容量为设置的容量（会变成128,100会向上取最近的2的幂次的128）
        System.out.println("添加一个值后的容量："+getCapacity(map));
        for(int i=1;i<100;i++){
            map.put("key"+i,"value"+i);
        }
        //当添加超过128*0.75时，扩容了
        System.out.println("添加100个数据后容量："+getCapacity(map));
        for(int i=100;i<200;i++){
            map.put("key"+i,"value"+i);
        }
        //当添加超过256*0.75时，又扩容了
        System.out.println("扩容后容量："+getCapacity(map));
    }

    //反射获取HashMap容量（仅演示）
    private static int getCapacity(HashMap<String, String> map) {
        try {
            Field field = HashMap.class.getDeclaredField("table");
            field.setAccessible(true);
            Object[] table= (Object[]) field.get(map);
            return table!=null?table.length:0;
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }
}
