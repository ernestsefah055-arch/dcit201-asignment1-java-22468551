// Name: Ernest Sefah Agyapong | Student ID: 22468551 | Question 1

public class Employee {
    private final String name;
    private final String staffId;
    private final double monthlySalary;

    public Employee(String staffId, String name, double monthlySalary) {
        if (staffId == null || staffId.isBlank()) {
            throw new IllegalArgumentException("Staff ID cannot be blank.");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be blank.");
        }
        if (monthlySalary < 0) {
            throw new IllegalArgumentException("Monthly salary cannot be negative.");
        }
        this.staffId = staffId;
        this.name = name;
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
        return String.format("[%s] %s | Role: %s | Pay: GHS %.2f",
                getStaffId(), getName(), getRole(), calculatePay());
    }
}