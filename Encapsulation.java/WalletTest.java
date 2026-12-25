public class WalletTest {

    public static void main(String[] args){
        MomoWallet momoWallet1 = new MomoWallet("Kofi","0567898767", "4567");
        MomoWallet momoWallet2 = new MomoWallet("Kwame", "0204987397", "2435");

        momoWallet1.deposit(50);
        momoWallet1.withdraw(20,"4567");

    }
}
