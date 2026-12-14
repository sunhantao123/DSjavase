package segment9;

import java.util.LinkedList;

public class LinkedListDemo {public static void main(String[] args) {
    LinkedList<String> beadDrawer = new LinkedList<>();

    // 首尾添加
    beadDrawer.addFirst("首珠");
    beadDrawer.addLast("尾珠");
    beadDrawer.add("中间珠1");
    beadDrawer.add("中间珠2");
    System.out.println("珠串：" + beadDrawer); // [首珠, 尾珠, 中间珠1, 中间珠2]

    // 首尾操作
    String first = beadDrawer.getFirst();
    String last = beadDrawer.getLast();
    System.out.println("首珠：" + first + "，尾珠：" + last); // 首珠，中间珠2

    // 移除首尾
    beadDrawer.removeFirst();
    beadDrawer.removeLast();
    System.out.println("移除首尾后：" + beadDrawer); // [尾珠, 中间珠1]
}
}
