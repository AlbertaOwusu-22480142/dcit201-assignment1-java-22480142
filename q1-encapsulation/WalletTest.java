// Name: Alberta Abena Dentaa Owusu
// Student ID: 22480142
// Question: 1 - Encapsulation

public class WalletTest {

    public static void main(String[] args) {

        // Create two wallets
        MoMoWallet wallet1 = new MoMoWallet("Alberta Owusu", "0240000001", "1234");
        MoMoWallet wallet2 = new MoMoWallet("Celine Asare", "0240000002", "9648");

        // Test deposits
        System.out.println("Deposit GHS 1000: " + wallet1.deposit(1000));
        System.out.println("Deposit GHS 0: " + wallet1.deposit(0));
        System.out.println("Alberta's balance: GHS " + wallet1.getBalance());

        // Test withdrawals
        System.out.println("Wrong PIN withdrawal: " + wallet1.withdraw(200, "0000"));
        System.out.println("Correct PIN withdrawal: " + wallet1.withdraw(200, "1234"));
        System.out.println("Alberta's balance: GHS " + wallet1.getBalance());

        // Test transfer
        System.out.println("Transfer GHS 300 to Celine: " + wallet1.transfer(wallet2, 300, "1234"));
        System.out.println("Alberta's balance: GHS " + wallet1.getBalance());
        System.out.println("Celine's balance: GHS " + wallet2.getBalance());

        // Test insufficient balance
        System.out.println("Withdraw GHS 1000: " + wallet1.withdraw(1000, "1234"));

        // Test daily withdrawal limit
        wallet1.deposit(5000);
        System.out.println("Withdraw GHS 4500: " + wallet1.withdraw(4500, "1234"));
        System.out.println("Withdraw GHS 1 more: " + wallet1.withdraw(1, "1234"));

        // Test PIN change using Celine's wallet
        System.out.println("Change PIN: " + wallet2.changePin("9648", "8642"));
        System.out.println("Old PIN withdrawal: " + wallet2.withdraw(100, "9648"));
        System.out.println("New PIN withdrawal: " + wallet2.withdraw(100, "8642"));

        // Test invalid phone number
        try {
            new MoMoWallet("Esi", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone number rejected: " + e.getMessage());
        }

        // Test invalid transfers
        System.out.println("Transfer to null: " + wallet1.transfer(null, 100, "1234"));
        System.out.println("Transfer to same wallet: " + wallet1.transfer(wallet1, 100, "1234"));

        // Display final wallet details
        System.out.println("\n--- FINAL WALLET DETAILS ---");
        System.out.println(wallet1);
        System.out.println(wallet2);

        System.out.println("Alberta's transactions: " + wallet1.getTransactionCount());
        System.out.println("Celine's transactions: " + wallet2.getTransactionCount());
    }
}