
public class PayrollTest {

    public static void main(String[] args) {

        Employee[] staff = {
            new Employee("Kwame", "ST001", 5000),
            new HourlyEmployee("Ama", "ST002", 25, 180),
            new CommissionEmployee("Kofi", "ST003", 3000, 20000, 0.05),
            new Intern("Akosua", "ST004")
        };

        System.out.println("STAFF PAYROLL");
        System.out.println("==============================");

        for (Employee employee : staff) {
            System.out.println(employee);
        }

        System.out.println("==============================");

        System.out.println("Total Payroll: GHS "
                + Payroll.totalPayroll(staff));

        System.out.println("10% Bonus for Kwame: GHS "
                + Payroll.calculateBonus(staff[0]));

        System.out.println("15% Bonus for Kwame: GHS "
                + Payroll.calculateBonus(staff[0], 15));

        System.out.println("==============================");

        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}
