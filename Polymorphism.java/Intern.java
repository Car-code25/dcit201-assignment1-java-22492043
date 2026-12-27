// Carmichael Ntim     //22492043      // Question 3


public class Intern extends Employee{
    private  final double fixedStipend = 1200;

    Intern(String name, String staff_Id){
        super(name, staff_Id, 1200);

    }


    @Override
    public String getRole(){
        return "Intern";
    }
}
