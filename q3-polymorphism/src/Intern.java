// Name: Ernest Sefah Agyapong | Student ID: 22468551 | Question 1

public class Intern extends Employee {
    private static final double FIXED_STIPEND = 1200.0;

    public Intern(String staffId, String name) {
        super(staffId, name, FIXED_STIPEND);
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}
