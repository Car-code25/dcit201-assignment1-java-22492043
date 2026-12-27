//Carmichael Ntim        //22492043             //Question 4
public class EmailNotification extends Notification implements Schedulable{
    EmailNotification(String recipient, String message){
        super(recipient, message);
    }
    @Override
    public boolean IsValidRecipient(){
        if(getRecipient().contains("@ .")){
            System.out.println("Valid email");
            return true;

        }
        else{
            System.out.println("Invalid email");
            return false;
        }
    }






    @Override
    public String schedule(String dateTime){
        return "Date:" + " " + dateTime;
    }

    @Override
    public String getChannel(){
        return "Email";
    }

    @Override
    public double getCost(){
        return 0.00;
    }

}
