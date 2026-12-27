// Name: Tsakele-Larsey Perez Nii Nai
// Student ID: 22444581
// Question 1: Encapsulation (Mobile Money Wallet) - test program

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

public class MoMoWalletTest {

    private static int passed = 0;
    private static int failed = 0;

    // Holds a piece of code that is expected to throw an exception
    private interface Action {
        void run();
    }

    public static void main(String[] args) {
        testConstructor();
        testDeposit();
        testWithdraw();
        testTransfer();
        testChangePin();
        testGettersAndToString();
        testEncapsulation();

        System.out.println();
        System.out.println("Passed: " + passed + "   Failed: " + failed);
    }

    private static void testConstructor() {
        System.out.println("\n=== Constructor ===");
        MoMoWallet w = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        check("valid wallet is created", w != null);
        check("new wallet starts with balance 0", w.getBalance() == 0.0);
        check("phone not starting with 0 is rejected",
              throwsIAE(() -> new MoMoWallet("Kofi", "1241234567", "1234")));
        check("phone with 9 digits is rejected",
              throwsIAE(() -> new MoMoWallet("Kofi", "024123456", "1234")));
        check("phone with 11 digits is rejected",
              throwsIAE(() -> new MoMoWallet("Kofi", "02412345678", "1234")));
        check("phone with letters is rejected",
              throwsIAE(() -> new MoMoWallet("Kofi", "024ABC4567", "1234")));
        check("PIN with 3 digits is rejected",
              throwsIAE(() -> new MoMoWallet("Kofi", "0241234567", "123")));
        check("PIN with 5 digits is rejected",
              throwsIAE(() -> new MoMoWallet("Kofi", "0241234567", "12345")));
        check("PIN with letters is rejected",
              throwsIAE(() -> new MoMoWallet("Kofi", "0241234567", "12a4")));
    }

    private static void testDeposit() {
        System.out.println("\n=== Deposit ===");
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        check("deposit of 1500 succeeds", ama.deposit(1500));
        check("balance is 1500 after deposit", ama.getBalance() == 1500.0);
        check("deposit of 0 is rejected", !ama.deposit(0));
        check("negative deposit is rejected", !ama.deposit(-50));
        check("balance unchanged by rejected deposits", ama.getBalance() == 1500.0);
        check("only the successful deposit is counted", ama.getTransactionCount() == 1);
    }

    private static void testWithdraw() {
        System.out.println("\n=== Withdraw and daily limit ===");
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        ama.deposit(1500);

        check("withdraw with wrong PIN is rejected", !ama.withdraw(200, "9999"));
        check("withdraw of 0 is rejected", !ama.withdraw(0, "1234"));
        check("negative withdrawal is rejected", !ama.withdraw(-10, "1234"));
        check("withdraw more than balance is rejected", !ama.withdraw(2000, "1234"));
        check("valid withdrawal of 500 succeeds", ama.withdraw(500, "1234"));
        check("balance is 1000 after withdrawing 500", ama.getBalance() == 1000.0);
        check("2 transactions so far (deposit + withdrawal)", ama.getTransactionCount() == 2);

        ama.deposit(10000);  // balance 11000, 3 transactions
        // 500 already withdrawn today, so 500 + 4600 = 5100 is above the 5000 limit
        check("withdrawal that goes over DAILY_LIMIT is rejected", !ama.withdraw(4600, "1234"));
        // 500 + 4500 = 5000, which is exactly the limit, so it is allowed
        check("withdrawal that reaches DAILY_LIMIT exactly succeeds", ama.withdraw(4500, "1234"));
        check("balance is 6500 after the two withdrawals", ama.getBalance() == 6500.0);
        check("any further withdrawal today is rejected", !ama.withdraw(1, "1234"));
        check("4 successful transactions in total", ama.getTransactionCount() == 4);
    }

    private static void testTransfer() {
        System.out.println("\n=== Transfer ===");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0551112222", "4321");
        MoMoWallet yaw = new MoMoWallet("Yaw Asante", "0201234567", "5555");
        kofi.deposit(13000);

        check("transfer to null receiver is rejected", !kofi.transfer(null, 100, "4321"));
        check("transfer to the same wallet is rejected", !kofi.transfer(kofi, 100, "4321"));
        check("transfer with wrong PIN is rejected", !kofi.transfer(yaw, 100, "0000"));
        check("transfer of 0 is rejected", !kofi.transfer(yaw, 0, "4321"));
        check("transfer more than balance is rejected", !kofi.transfer(yaw, 20000, "4321"));
        check("valid transfer of 1000 succeeds", kofi.transfer(yaw, 1000, "4321"));
        check("sender balance is 12000 after transfer", kofi.getBalance() == 12000.0);
        check("receiver balance is 1000 after transfer", yaw.getBalance() == 1000.0);
        check("transfer counts as one sender transaction", kofi.getTransactionCount() == 2);
        check("receiver's deposit counts as one transaction", yaw.getTransactionCount() == 1);
        // 1000 already sent today, so 1000 + 4500 = 5500 is above the limit (balance is enough)
        check("transfer that breaks the daily limit is rejected", !kofi.transfer(yaw, 4500, "4321"));
        check("balances unchanged by rejected transfer",
              kofi.getBalance() == 12000.0 && yaw.getBalance() == 1000.0);
    }

    private static void testChangePin() {
        System.out.println("\n=== Change PIN ===");
        MoMoWallet esi = new MoMoWallet("Esi Owusu", "0271234567", "1111");
        check("change PIN with wrong old PIN is rejected", !esi.changePin("0000", "2222"));
        check("new PIN with 3 digits is rejected", !esi.changePin("1111", "222"));
        check("new PIN with letters is rejected", !esi.changePin("1111", "22ab"));
        check("valid PIN change succeeds", esi.changePin("1111", "2222"));

        esi.deposit(500);
        check("withdraw with the old PIN now fails", !esi.withdraw(100, "1111"));
        check("withdraw with the new PIN works", esi.withdraw(100, "2222"));
        check("balance is 400 after withdrawal", esi.getBalance() == 400.0);
    }

    private static void testGettersAndToString() {
        System.out.println("\n=== Getters and toString ===");
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        ama.deposit(1200);
        check("getOwnerName() returns the owner", ama.getOwnerName().equals("Ama Mensah"));
        check("getPhoneNumber() returns the full number", ama.getPhoneNumber().equals("0241234567"));
        check("getMaskedPhone() returns 024****567", ama.getMaskedPhone().equals("024****567"));
        check("getBalance() returns 1200.0", ama.getBalance() == 1200.0);
        check("getTransactionCount() returns 1", ama.getTransactionCount() == 1);
        check("toString() matches the required format",
              ama.toString().equals("Ama Mensah (024****567): GHS 1200.00"));
        System.out.println("toString() output: " + ama);
    }

    private static void testEncapsulation() {
        System.out.println("\n=== Encapsulation ===");
        check("getPin() does not exist", !hasMethod("getPin"));
        check("setBalance() does not exist", !hasMethod("setBalance"));
        check("DAILY_LIMIT is 5000.0", MoMoWallet.DAILY_LIMIT == 5000.0);
        check("balance field is private", isPrivate("balance"));
        check("pin field is private", isPrivate("pin"));
        check("withdrawnToday field is private", isPrivate("withdrawnToday"));
        check("transactionCount field is private", isPrivate("transactionCount"));
        check("phoneNumber field is private and final", isPrivate("phoneNumber") && isFinal("phoneNumber"));
    }

    // ----- Helper methods for the tests -----

    // Prints PASS or FAIL for one check and keeps count
    private static void check(String label, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + label);
        } else {
            failed++;
            System.out.println("FAIL: " + label);
        }
    }

    // Returns true if the code inside action throws IllegalArgumentException
    private static boolean throwsIAE(Action action) {
        try {
            action.run();
            return false;
        } catch (IllegalArgumentException e) {
            return true;
        }
    }

    private static boolean hasMethod(String name) {
        for (Method m : MoMoWallet.class.getDeclaredMethods()) {
            if (m.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isPrivate(String fieldName) {
        return Modifier.isPrivate(fieldModifiers(fieldName));
    }

    private static boolean isFinal(String fieldName) {
        return Modifier.isFinal(fieldModifiers(fieldName));
    }

    private static int fieldModifiers(String fieldName) {
        try {
            Field f = MoMoWallet.class.getDeclaredField(fieldName);
            return f.getModifiers();
        } catch (NoSuchFieldException e) {
            return 0;
        }
    }
}