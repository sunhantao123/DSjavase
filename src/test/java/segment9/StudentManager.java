package segment9;

import java.util.ArrayList;
import java.util.List;

public class StudentManager {
    public static void main(String[] args) {
        List<Student> studentList= new ArrayList<>();
        studentList.add(new Student("李四",18));
        studentList.add(new Student("王五",20));

        for (Student stu:studentList){
            System.out.println(stu);
        }
    }
}
