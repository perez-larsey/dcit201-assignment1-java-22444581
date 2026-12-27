// Name: Tsakele-Larsey Perez Nii Nai
// Student ID: 22444581
// Testing: demonstrates the MoMoWallet class with two wallets

public class WalletTest {

    public static void main(String[] args) {
        // Create two wallets
        MoMoWallet tina = new MoMoWallet("Tina Sabrina", "0243128910", "9810");
        MoMoWallet letsa = new MoMoWallet("Letsa Polly", "0565437801", "1192");

        System.out.println("=== Deposits ===");
        show("Valid deposit of 2000 into Tina's wallet", tina.deposit(2000));
        show("Invalid deposit of -100 into Tina's wallet", tina.deposit(-100));

        System.out.println("\n=== Withdrawals ===");
        show("Withdrawal of 300 with a wrong PIN", tina.withdraw(300, "0000"));
        show("Successful withdrawal of 300 with the correct PIN", tina.withdraw(300, "9810"));

        System.out.println("\n=== Transfer ===");
        show("Transfer of 500 from Tina to Letsa", tina.transfer(letsa, 500, "9810"));

        System.out.println("\n=== Withdrawal larger than the balance ===");
        show("Letsa withdraws 1000 with a balance of 500", letsa.withdraw(1000, "1192"));

        System.out.println("\n=== Withdrawal that breaks the daily limit ===");
        tina.deposit(10000);  // Give Tina enough money that the daily limit is the only reason to refuse
        show("Tina withdraws 4900 (800 already out today, limit 5000)", tina.withdraw(4900, "9810"));

        System.out.println("\n=== PIN change ===");
        show("Change Tina's PIN from 9810 to 5678", tina.changePin("9810", "5678"));
        show("Withdrawal of 100 with the old PIN", tina.withdraw(100, "9810"));
        show("Withdrawal of 100 with the new PIN", tina.withdraw(100, "5678"));

        System.out.println("\n=== Invalid phone number ===");
        try {
            new MoMoWallet("Efua Owusu", "1234567890", "1111");
            System.out.println("Phone number accepted (this should not happen)");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println("\n=== Final wallet details ===");
        System.out.println(tina + " | transactions: " + tina.getTransactionCount());
        System.out.println(letsa + " | transactions: " + letsa.getTransactionCount());
    }

    // Prints whether a step succeeded or was rejected
    private static void show(String step, boolean success) {
        System.out.println(step + ": " + (success ? "SUCCESS" : "REJECTED"));
    }
}