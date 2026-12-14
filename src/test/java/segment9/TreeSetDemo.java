package segment9;

import java.util.Comparator;
import java.util.TreeSet;



public class TreeSetDemo {
    public static void main(String[] args) {
        TreeSet<Student> studentTreeSet=new TreeSet<Student>();
        studentTreeSet.add(new Student("张三",85));
        studentTreeSet.add(new Student("李四",90));
        studentTreeSet.add(new Student("王五",80));


        System.out.println("按成绩排序");
        for(Student s:
                studentTreeSet){
            System.out.println(s);
        }

        TreeSet<Student> nameLengthSet=new TreeSet<>(new Comparator<Student>() {
            @Override
            public int compare(Student o1, Student o2) {
                return o1.name.length()-o2.name.length();
            }
        });
        nameLengthSet.addAll(studentTreeSet);
        nameLengthSet.add(new Student("涤生",100));
        nameLengthSet.add(new Student("涤生1",100));
        System.out.println("按姓名的长度排序");
        for (Student s :
                nameLengthSet) {
            System.out.println(s);
        }
        System.out.println("集合长度："+nameLengthSet.size());
    }
    }

