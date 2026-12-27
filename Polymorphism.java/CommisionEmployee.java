// Carmichael Ntim     //22492043      // Question 3


public class CommisionEmployee extends Employee{
    private double baseSalary;
    private int totalSales;
    private double commissionRate;

    CommisionEmployee(String name, String staff_Id, double monthly_Salary, double baseSalary, int totalSales, double commissionRate){
        super(name, staff_Id, monthly_Salary);
        this.baseSalary = baseSalary;
        this.totalSales = totalSales;
        this.commissionRate = commissionRate;
    }

    public double getTotalSales() {
        return totalSales;
    }



    public double commissionEmployeePay(int totalSales, double commissionRate){
        return super.calculatePay() + totalSales * commissionRate;
    }


    @Override
    public String getRole(){
        return "Commission";
    }
}
