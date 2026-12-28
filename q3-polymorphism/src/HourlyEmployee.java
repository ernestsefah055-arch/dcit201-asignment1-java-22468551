// Name: Ernest Sefah Agyapong | Student ID: 22468551 | Question 1

public class HourlyEmployee extends Employee {
    private static final double REGULAR_HOURS_CAP = 160.0;
    private static final double OVERTIME_MULTIPLIER = 1.5;

    private final double hourlyRate;
    private final double hoursWorked;

    public HourlyEmployee(String staffId, String name, double hourlyRate, double hoursWorked) {
        super(staffId, name, 0.0);
        if (hourlyRate < 0 || hoursWorked < 0) {
            throw new IllegalArgumentException("Hourly rate and hours worked cannot be negative.");
        }
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public double calculatePay() {
        double regularHours = Math.min(hoursWorked, REGULAR_HOURS_CAP);
        double overtimeHours = Math.max(0.0, hoursWorked - REGULAR_HOURS_CAP);
        return (regularHours * hourlyRate) + (overtimeHours * hourlyRate * OVERTIME_MULTIPLIER);
    }

    @Override
    public String getRole() {
        return "Hourly";
    }
}