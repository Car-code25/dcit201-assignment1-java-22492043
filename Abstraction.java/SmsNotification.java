public class SmsNotification extends Notification implements Schedulable{

    SmsNotification(String recipient, String message){
        super(recipient, message);

    }
    @Override
    public boolean IsValidRecipient() {

        String recipient = getRecipient();

        if (recipient.length() == 10 && recipient.charAt(0) == '0') {
            return true;
        }
        else {
            return false;
        }
    }

    public double getCost() {

        int length = getMessage().length();

        return Math.ceil(length / 160.0) * 0.05;
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public String schedule(String dateTime){
        return "Date:" + " " + dateTime;
    }
}
