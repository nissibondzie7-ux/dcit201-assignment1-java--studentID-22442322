
public class Payroll {

    public static double totalPayroll(Employee[] staff) {
        double total = 0;

        for (Employee employee : staff) {
            total += employee.calculatePay();
        }

        return total;
    }

    // Bonus: 10% of employee pay
    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 0.10;
    }

    // Overloaded bonus method
    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * (percent / 100);
    }

    public static String describe(Employee e) {

        if (e instanceof HourlyEmployee hourly) {
            return e.getName() + " worked "
                    + hourly.getHoursWorked() + " hours.";

        } else if (e instanceof CommissionEmployee commission) {
            return e.getName() + " made sales of GHS "
                    + commission.getSalesTotal() + ".";

        } else if (e instanceof Intern) {
            return e.getName() + " is on a fixed stipend.";

        } else {
            return e.getName() + " receives a fixed monthly salary.";
        }
    }
}
