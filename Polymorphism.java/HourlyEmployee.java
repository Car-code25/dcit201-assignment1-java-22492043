// Carmichael Ntim     //22492043      // Question 3


public class HourlyEmployee extends Employee {
    private double hourlyRate;
    private int hoursWorked;
    HourlyEmployee(String name, String staff_Id, double monthly_Salary, double hourlyRate, int hoursWorked){
        super(name,staff_Id,monthly_Salary);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    public double calculateHourlyEmployeePay(double hourlyRate, int hoursWorked){
        if(hoursWorked<=160){
            return hoursWorked * hourlyRate;
        }

        else{
            double overtimePay = (hoursWorked-160) *(hourlyRate * 1.5);
            return (160  * hourlyRate) + overtimePay;
        }

    }
    @Override
    public String getRole(){
        return "Hourly";
    }

}
