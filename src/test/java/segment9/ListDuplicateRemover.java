package segment9;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ListDuplicateRemover {
    public static <T> List<T> removeDuplicates(List<T> list) {
        Set<T> set = new HashSet<>(list);
        return new ArrayList<>(set);
    }

    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(2);
        numbers.add(2);
        numbers.add(3);
        numbers.add(3);
        numbers.add(3);

        List<Integer> uniqueNumbers = removeDuplicates(numbers);
        System.out.println("去重前：" + numbers); // [1, 2, 2, 3, 3, 3]
        System.out.println("去重后：" + uniqueNumbers); // [1, 2, 3]
    }
}
