public class MomoWallet {
    private String ownerName;
    private static String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;
    public static final double DAILY_LIMIT = 5000.0;

    MomoWallet(String ownerName, String phoneNumber, String pin) {
        this.ownerName = ownerName;
        if (phoneNumber.length() > 0 && phoneNumber.charAt(0) == '0') {
            this.phoneNumber = phoneNumber;
        } else {
            System.out.println("Invalid phone number");
        }
        if (pin.length() == 4) {
            this.pin = pin;
        } else {
            System.out.println("Invalid pin");
        }


    }



    boolean deposit(double amount) {
        if (amount > 0) {
            balance +=  amount;
            return true;

        } else {
            System.out.println("Enter a valid amount");
            return false;
        }


    }

    boolean withdraw(double amount, String pin){
        if(pin==pin && amount>0 && amount<balance && amount == balance && withdrawnToday<DAILY_LIMIT && withdrawnToday==DAILY_LIMIT){
            double availableBalance = balance-amount;
            System.out.println("Amount Withdrawn:" + amount);
            System.out.println("Available Balance:" + availableBalance);
            return true;
        }
        else{
            System.out.println("Invalid pin or Invalid amount entered");
            return false;
        }
    }



     boolean changePin(String oldPin, String newPin){
        if(oldPin==pin && newPin.length()>4){
            System.out.println("Your pin has been reset to:" + newPin);
            return true;
        }
        else{
            System.out.println("Incorrect pin");
            return false;
        }
     }

    public String getOwnerName() {
        return ownerName;
    }
    public String getPhoneNumber(){
        return phoneNumber;
    }
    public double getBalance(){
        return balance;
    }
    public int getTransactionCount(){
        return transactionCount;
    }

    public String getMaskedPhone(){
        return phoneNumber.substring(0,10);
    }
    @Override
    public String toString(){
        return getOwnerName() + "(" + getMaskedPhone() + "): GHS " + String.format("%.2f",balance);
    }

}

