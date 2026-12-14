package segment9;

import segment5.Equals;

import java.util.HashSet;

public class HashSetDemo {
    public static void main(String[] args) {
        HashSet<Person> personSet= new HashSet<>();


        personSet.add(new Person("小明",18));
        personSet.add(new Person("小明",18));

        System.out.println(personSet.size());
    }
}
