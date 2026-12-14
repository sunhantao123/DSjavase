package segment4;

public class Manager extends Employee {
    private double monthlySalary;
    private double bonus;

    public Manager(String name, String id, MyDate birthday, double monthlySalary, double bonus) {
        super(name, id, birthday);
        this.monthlySalary = monthlySalary;
        this.bonus = bonus;
    }

    @Override
    public double earnings() {
        return monthlySalary + bonus;
    }

    @Override
    public String toString() {
        return "经理：" + super.toString();
    }
}
