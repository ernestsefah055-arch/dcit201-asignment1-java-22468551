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
