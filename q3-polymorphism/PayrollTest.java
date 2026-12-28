public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama Mensah", "Emp001", 5000),
            new HourlyEmployee("Kofi Asare", "Emp002", 20, 180),
            new CommissionEmployee("Abena Owusu", "Emp003", 2000, 10000, 0.05),
            new Intern("Kwame Boateng", "Emp004")
        };
        for (Employee employee : staff) {
            System.out.println(employee);
            System.out.println(Payroll.describe(employee));
            System.out.printf("10%% Bonus: GHS %.2f%n",
                    Payroll.calculateBonus(employee));
            System.out.println("--------------------------------");
        }
        System.out.printf("Total Payroll: GHS %.2f%n",
                Payroll.totalPayroll(staff));
        System.out.printf("Ama's 15%% Bonus: GHS %.2f%n",
                Payroll.calculateBonus(staff[0], 15));
    }
}