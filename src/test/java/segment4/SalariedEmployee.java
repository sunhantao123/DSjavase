package segment4;

class SalariedEmployee extends Employee {
    private double monthlySalary;

    public SalariedEmployee(String name, String id, MyDate birthday, double monthlySalary) {
        super(name, id, birthday);
        this.monthlySalary = monthlySalary;
    }

    @Override
    public double earnings() {
        return monthlySalary;
    }

    @Override
    public String toString() {
        return "普通员工：" + super.toString();
    }
}