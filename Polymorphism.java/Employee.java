// Carmichael Ntim      //22492043            //Question 3

public class Employee {
    private String name;
    private String staffId;
    private double monthlySalary;

    Employee(String name, String staff_Id, double monthly_Salary){
        this.name = name;
        staffId = staff_Id;
        monthlySalary = monthly_Salary;
    }

    public String getName(){
        return name;
    }

    public String getStaffId(){
        return staffId;
    }

    public double calculatePay(){
        return monthlySalary;
    }

    public String getRole(){
        return "Salaried";
    }

    @Override
    public String toString(){
        return "Staff Id:" + " " + getStaffId()+ " " + "Name:" + " " + getName() + " " +  "Role:" + " " + getRole() +  "Pay:" + " " + calculatePay();
    }

    


}
