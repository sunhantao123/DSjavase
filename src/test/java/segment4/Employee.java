package segment4;

public abstract class Employee {
    private String id;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public MyDate getBirthday() {
        return birthday;
    }

    public void setBirthday(MyDate birthday) {
        this.birthday = birthday;
    }

    private String name;
    private MyDate birthday;

    public Employee (String id,String name,MyDate birthday){
    this.name=name;
    this.id=id;
    this.birthday=birthday;}
    public abstract double earnings();

    @Override
    public String toString() {
        return "姓名：" + name + "，工号：" + id + "，生日：" + birthday.toDateString();
}}
