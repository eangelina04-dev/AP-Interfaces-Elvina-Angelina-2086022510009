package labinheritance;

public class HourlyEmployee extends Employee {
    private double hourlySalary;
    private double hours; 

    public HourlyEmployee(String name, String id, double hourlySalary, double hours) {
        super(name, id);
        this.hourlySalary = hourlySalary;
        this.hours = hours;
    }

    @Override
    public double getPaymentAmount() {
        return hourlySalary * hours;
    }
}