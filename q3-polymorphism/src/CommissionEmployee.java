// Name: Ernest Sefah Agyapong | Student ID: 22468551 | Question 1

public class CommissionEmployee extends Employee {
    private final double salesTotal;
    private final double commissionRate;

    public CommissionEmployee(String staffId, String name, double baseSalary,
                              double salesTotal, double commissionRate) {
        super(staffId, name, baseSalary);
        if (salesTotal < 0 || commissionRate < 0) {
            throw new IllegalArgumentException("Sales total and commission rate cannot be negative.");
        }
        this.salesTotal = salesTotal;
        this.commissionRate = commissionRate;
    }

    public double getSalesTotal() {
        return salesTotal;
    }

    public double getCommissionRate() {
        return commissionRate;
    }

    @Override
    public double calculatePay() {
        return super.calculatePay() + (salesTotal * commissionRate);
    }

    @Override
    public String getRole() {
        return "Commission";
    }
}