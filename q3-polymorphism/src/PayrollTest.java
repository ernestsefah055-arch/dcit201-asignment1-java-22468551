// Name: Ernest Sefah Agyapong | Student ID: 22468551 | Question 1

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
                new Employee("EMP-001", "Ama Mensah", 4500.0),
                new HourlyEmployee("EMP-002", "Kwame Boateng", 35.0, 175.0),
                new CommissionEmployee("EMP-003", "Esi Owusu", 2500.0, 18000.0, 0.08),
                new Intern("EMP-004", "Kojo Appiah")
        };

        System.out.println("=== Staff Payroll Breakdown ===");
        for (Employee employee : staff) {
            System.out.println(employee);
        }

        System.out.printf("%nTotal Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        Employee sample = staff[2]; // CommissionEmployee
        System.out.printf("%nBonus for %s (default 10%%): GHS %.2f%n",
                sample.getName(), Payroll.calculateBonus(sample));
        System.out.printf("Bonus for %s (custom 15%%): GHS %.2f%n",
                sample.getName(), Payroll.calculateBonus(sample, 15.0));

        System.out.println("\n=== Pay Basis Descriptions ===");
        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}
