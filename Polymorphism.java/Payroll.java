// Carmichael Ntim     //22492043      // Question 3

public class Payroll {

    public double totalPayroll(Employee[] staff) {
        double total = 0;

        for(Employee employee : staff) {
            total += employee.calculatePay();
        }

        return total;
    }

    public double calculateBonus(Employee e) {
        return 0.1 * e.calculatePay();
    }

    public double calculateBonus(Employee e, double percent) {
        return (percent / 100) * e.calculatePay();
    }

    public void describe(Employee e) {

        if (e instanceof HourlyEmployee h) {
            System.out.println("Hourly employee worked " + h.getHoursWorked() + " hours.");
        }

        else if (e instanceof CommissionEmployee c) {
            System.out.println("Commission employee sold " + c.getTotalSales());
        }

        else {
            System.out.println("Employee is on a fixed amount.");
        }
    }

}
