package segment4;

public class PayrollSystem {
    public static void main(String[] args) {
        //创建员工数组
        Employee[] employees={
                new SalariedEmployee("张三","E001",new MyDate(1900,5,15),5000),
                new Manager("李四","E002",new MyDate(1985,6,20),8000,2000),
                new SalariedEmployee("王五","E003",new MyDate(1995,6,5),4500)
        };
        int currentMonth=6;//当前月份
        System.out.println("本月员工工资单:");
        for (Employee emp:employees){
            System.out.println(emp);
            double salary=emp.earnings();
            //生日加薪
            if(emp.getBirthday().isBirthMonth(currentMonth)){
                salary+=100;
                System.out.println("生日福利工资加薪100元");
            }
            System.out.println("月工资:"+salary+"元");
        }

    }
}
