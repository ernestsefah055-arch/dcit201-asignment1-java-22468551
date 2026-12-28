# dcit201-asignment1-java-22468551
Name: Agyapong Ernest Sefah

Student Id:22468551
Link to my repository;https://github.com/ernestsefah055-arch/dcit201-assignment1-java-22468551.git
For the encapsulation, there are no setters because a 
setter will let outside code bypass every business rule in the wallet:
1.Negative, zero, NaN, or infinite balances could be injected directly.

2.PIN verification, overdraft checks, and DAILY_LIMIT (5000.0) could be skipped.

3.balance, withdrawnToday, and transactionCount would easily drift out of sync, breaking audit logs and reconciliation.

All balance changes must instead go through deposit(), withdraw(), and transfer().

There is no getter for pin  to prevent any external person from accessing it from other classes. Pin verification must strictly stay in it's own method

Also, if the balance were public, an external code could arbitrarily drain or set invalid balance.

          INHERITANCE
        Class Hierachy
            Vehicle
           /   |   \
      Trotro Taxi  IntercityBus
                       |
                     VipBus


        Compiler Error
'getRegistrationNumber()' cannot override 'getRegistrationNumber()' in 'Vehicle'; overridden method is final
Why this happens: Vehicle.getRegistrationNumber() is declared final, which locks its implementation so no 
subclass can replace it. That guarantees registration numbers stay consistent across every vehicle type and 


POLYMORPHISM
Compile-time polymorphism (overloading): Payroll.calculateBonus(Employee) and Payroll.calculateBonus(Employee, double) 

Run-time polymorphism (overriding): calculatePay(), getRole(), and toString()

Why roles still print correctly in Employee[]: The array only limits what the compiler allows you to call. Each slot still holds a real subclass object (HourlyEmployee, CommissionEmployee, Intern), and Employee.toString() calls getRole() and calculatePay() dynamically, so the subclass versions run.

ABSTRACTION
Compiler error: Notification is abstract; cannot be instantiated
Notification raw = new Notification("test", "hello");
Notification has abstract methods without bodies, so Java does not allow direct instantiation.Only concrete subclasses can be created with new.

Notification is an abstract class because it keeps shared fields (recipient, message), a constructor, and a locked final template method (send()), while Schedulable is an interface because it contains no instance state or constructor.

HOW TO RUN EACH QUESTION
### In an IDE (IntelliJ IDEA / VS Code / Eclipse)
Open the repository, mark `q1-encapsulation`, `q2-inheritance`, `q3-polymorphism`, and `q4-abstraction` as separate source roots (no `package` statements are used), and run each test class:
- **Q1:** `WalletTest`
- **Q2:** `VehicleTest`
- **Q3:** `PayrollTest`
- **Q4:** `NotificationTest`

OUTPUTS TO EACH QUESTION
q1-encapsulation:
Valid deposit (Ama 6000): true
Invalid deposit (Ama -50): false
Withdraw wrong PIN: false
Withdraw valid (Ama 500): true
Transfer Ama -> Kwame (1000): true
Self transfer rejected: true
Same-phone transfer rejected: true
Withdraw > balance (Kwame 5000): false
Withdraw > daily limit (Ama 4000): false
Change PIN (1234 -> 2468): true
Withdraw with new PIN (Ama 100): true
Caught invalid phone: phoneNumber must be 10 digits starting with 0
Caught empty ownerName: ownerName cannot be empty
Caught invalid PIN: pin must be exactly 4 digits
Ama Mensah (024****567): GHS 4400.00 | txns: 4
Kwame Boateng (020****567): GHS 1000.00 | txns: 1

Process finished with exit code 0

q2-inheritance
Reg: GR-1234-24 | Capacity: 15 | Route: Circle - Madina | 20 km Fare: GHS 19.00
Reg: GW-4410-23 | Capacity: 4 | A/C: Yes | 20 km Fare: GHS 48.00
Reg: GT-8821-24 | Capacity: 49 | Company: STC | 20 km Fare: GHS 55.00
Reg: GE-9001-25 | Capacity: 36 | Company: OA Travel | Wi-Fi: Yes | 20 km Fare: GHS 105.00

Process finished with exit code 0

q3-polymorphism
=== Staff Payroll Breakdown ===
[EMP-001] Ama Mensah | Role: Salaried | Pay: GHS 4500.00
[EMP-002] Kwame Boateng | Role: Hourly | Pay: GHS 6387.50
[EMP-003] Esi Owusu | Role: Commission | Pay: GHS 3940.00
[EMP-004] Kojo Appiah | Role: Intern | Pay: GHS 1200.00

Total Payroll: GHS 16027.50

Bonus for Esi Owusu (default 10%): GHS 394.00
Bonus for Esi Owusu (custom 15%): GHS 591.00

=== Pay Basis Descriptions ===
Ama Mensah is on a fixed amount (GHS 4500.00).
Kwame Boateng worked 175.0 hours.
Esi Owusu made GHS 18000.00 in sales.
Kojo Appiah is on a fixed amount (GHS 1200.00).

Process finished with exit code 0


q4-abstraction
=== Sending Notifications ===
SENT [SMS] to 0244123456 | "Registration closes Friday." | Cost: GHS 0.05
SENT [SMS] to 0559876543 | "Exam timetable update: AAAAAAA..." | Cost: GHS 0.10
FAILED [SMS] Invalid recipient: 12345
SENT [Email] to student@ug.edu.gh | "Welcome to Semester 2 orientat..." | Cost: GHS 0.00
FAILED [Email] Invalid recipient: broken-email
SENT [Push] to tok_98a7b6c5d4e3 | "New grade posted in portal." | Cost: GHS 0.00
FAILED [Push] Invalid recipient: tok_short
Total Cost (Valid Notifications): GHS 0.15

=== Scheduling Valid Schedulable Notifications ===
SCHEDULED [SMS] to 0244123456 for 2026-12-30 08:30
SCHEDULED [SMS] to 0559876543 for 2026-12-30 08:30
SCHEDULED [Email] to student@ug.edu.gh for 2026-12-30 08:30

Process finished with exit code 0


AI TOOL USAGE
Used an AI assistant for concept explanations, structuring, and README/test drafts; all code was reviewed, edited, and verified locally.
