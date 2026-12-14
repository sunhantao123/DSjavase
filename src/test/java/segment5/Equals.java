package segment5;

import java.util.Objects;

public class Equals {class Person {
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Person)) return false;
        Person person = (Person) o;
        return age == person.age && Objects.equals(name, person.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }

    String name;
    int age;

    // 重写equals方法，比较姓名和年龄

    }
}

