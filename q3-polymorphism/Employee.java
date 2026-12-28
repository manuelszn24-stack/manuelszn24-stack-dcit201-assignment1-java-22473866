// Name: Emmanuel Oforiquaye
// Student ID: 22473866
// Question: 3 - polymorphism
public class Employee {
    private String name;
    private String staffId;
    private double monthlySalary;
    public Employee(String name, String staffId, double monthlySalary) {
        this.name = name;
        this.staffId = staffId;
        this.monthlySalary = monthlySalary;
    }
    public String getName() {
        return name;
    }
    public String getStaffId() {
        return staffId;
    }
    public double calculatePay() {
        return monthlySalary;
    }
    public String getRole() {
        return "Salaried";
    }
    @Override
    public String toString() {
        return "Staff ID: " + staffId + " | Name: " + name + " | Role: " + getRole() + " | Pay: GHS " + String.format("%.2f", calculatePay());
    }
}