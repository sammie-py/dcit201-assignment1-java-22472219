// Samuel Opoku Acheampong | 22472219 | Question 1

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet Samuel = new MoMoWallet("Samuel Opoku Acheampong", "0537267706", "0123");
        MoMoWallet Barbara = new MoMoWallet("Barbara Bondzewa Turkson", "0597951247", "4826");

        System.out.println("Zero deposit: " + Barbara.deposit(0));
        System.out.println("Negative deposit: " + Barbara.deposit(-10));
        System.out.println("Deposit GHS 6000 for the semester: " + Barbara.deposit(6000));
        System.out.println("Wrong PIN: " + Barbara.withdraw(50, "3333"));
        System.out.println("Zero withdrawal: " + Barbara.withdraw(0, "0123"));
        System.out.println("Cash out GHS 200 at Legon: " + Barbara.withdraw(200, "0123"));
        System.out.println("Missing receiver: " + Barbara.transfer(null, 50, "0123"));
        System.out.println("Transfer to self: " + Barbara.transfer(Barbara, 50, "0123"));
        System.out.println("Send Samuel GHS 100 for printing: " + Barbara.transfer(Samuel, 100, "0123"));
        System.out.println("Samuel tries to withdraw GHS 150: " + Samuel.withdraw(150, "4826"));
        System.out.println("GHS 4701 would take today's total to GHS 5001: " + Barbara.withdraw(4701, "0123"));
        System.out.println("Incorrect old PIN: " + Barbara.changePin("9999", "5612"));
        System.out.println("Non-numeric new PIN: " + Barbara.changePin("0123", "56ab"));
        System.out.println("Change PIN: " + Barbara.changePin("0123", "5612"));
        System.out.println("Use old PIN: " + Barbara.withdraw(1, "0123"));
        System.out.println("Reach exactly GHS 5000 with new PIN: " + Barbara.withdraw(4700, "5612"));
        System.out.println("Transfer above daily limit: " + Barbara.transfer(Samuel, 1, "5612"));

        try {
            new MoMoWallet("Yaw", "2441234567", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone number");
        }

        try {
            new MoMoWallet("Yaw", "0241234567", "123");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid PIN");
        }

        System.out.println("Transactions: Barbara = " + Barbara.getTransactionCount()
                + ", Samuel = " + Samuel.getTransactionCount());
        System.out.println(Barbara);
        System.out.println(Samuel);
    }
}
