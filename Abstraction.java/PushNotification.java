public class PushNotification extends Notification{
    private String deviceToken;

    PushNotification(String recipient, String message){
        super(recipient,message);
    }
    @Override
    public boolean IsValidRecipient(){
        if(deviceToken.startsWith("tok_") && deviceToken.length()>=12){
            System.out.println("Is valid");
            return true;
        }
        else{
            System.out.println("Invalid");
            return false;
        }



    }
    @Override
    public String getChannel(){
        return "Push Notification";
    }
    @Override
    public double getCost(){
        return 0.00;
    }
}
