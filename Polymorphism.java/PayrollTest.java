//Carmichael Ntim           //22492043                 //Question 3

public class PayrollTest{

    public static void main(String[] args) {

            HourlyEmployee hourly = new HourlyEmployee(
                    "John",
                    "EMP001",
                    2500,
                    20,
                    180
            );

            CommissionEmployee commission = new CommissionEmployee(
                    "Peter",
                    "EMP002",
                    3000,
                    1500,
                    5000,
                    0.05
            );

            Intern intern = new Intern(
                    "David",
                    "EMP003"
            );

            Employee[] staff = {hourly, commission, intern};

            Payroll payroll = new Payroll();

            for (Employee employee : staff) {
                System.out.println(employee);
            }

            System.out.println("Total Payroll: GHS " + payroll.totalPayroll(staff));

            System.out.println("Bonus (10%): GHS " +
                    payroll.calculateBonus(hourly));

            System.out.println("Bonus (15%): GHS " +
                    payroll.calculateBonus(hourly, 15));

            for (Employee employee : staff) {
                payroll.describe(employee);
            }
        }

    }

