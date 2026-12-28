
// Name: Ernest Sefah Agyapong | Student ID: 22468551 | Question 1
import java.util.Locale;

public class MoMoWallet {
    public static final double DAILY_LIMIT = 5000.0;
    private final String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        if (ownerName == null || ownerName.isEmpty()) {
            throw new IllegalArgumentException("ownerName cannot be empty");
        }
        if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) {
            throw new IllegalArgumentException("phoneNumber must be 10 digits starting with 0");
        }
        if (pin == null || !pin.matches("\\d{4}")) {
            throw new IllegalArgumentException("pin must be exactly 4 digits");
        }
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;
    }

    public boolean deposit(double amount) {
        if (!isValidAmount(amount)) {
            return false;
        } else balance += amount;
        transactionCount++;
        return true;
    }

    public boolean withdraw(double amount, String pin) {
        if (!isValidAmount(amount)) {
            return false;
        }
        if (pin == null || !this.pin.equals(pin)) {
            return false;
        }
        if (amount > balance) {
            return false;
        }
        if (withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }
        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;
        return true;
    }

    public boolean transfer(MoMoWallet to, double amount, String pin) {
        if (to == null || to == this || to.phoneNumber.equals(this.phoneNumber)) {
            return false;
        }
        if (!isValidAmount(amount) || pin == null || !this.pin.equals(pin)) {
            return false;
        }
        if (amount > balance || withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }
        boolean withdrawn = this.withdraw(amount, pin);
        if (!withdrawn) {
            return false;
        }
        boolean deposited = to.deposit(amount);
        if (!deposited) {
            this.balance += amount;
            this.withdrawnToday -= amount;
            transactionCount--;
            return false;
        }
        return true;
    }

    public boolean changePin(String oldPin, String newPin) {
        if (oldPin == null || !this.pin.equals(oldPin)) {
            return false;
        }
        if (newPin == null || !newPin.matches("\\d{4}")) {
            return false;
        }
        this.pin = newPin;
        return true;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    }

    private boolean isValidAmount(double amount) {
        return !Double.isNaN(amount) && !Double.isInfinite(amount) && amount > 0.0;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%s (%s): GHS %.2f", ownerName, getMaskedPhone(), balance);
    }
}



