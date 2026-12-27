// Name: Tsakele-Larsey Perez Nii Nai
// Student ID: 22444581
// Question 1: Encapsulation (Mobile Money Wallet)

import java.util.Locale;

public class MoMoWallet {

    // Maximum total that can leave the wallet in one day (withdrawals and transfers out)
    public static final double DAILY_LIMIT = 5000.0;

    // Private fields: code outside this class cannot read or change them directly
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    // Constructor: checks the phone number and PIN before creating the wallet
    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        if (!isValidPhone(phoneNumber)) {
            throw new IllegalArgumentException("Phone number must be 10 digits starting with 0.");
        }
        if (!isValidPin(pin)) {
            throw new IllegalArgumentException("PIN must be exactly 4 digits.");
        }
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;
    }

    // Deposit. Amounts of 0 or less are rejected.
    public boolean deposit(double amount) {
        if (!isValidAmount(amount)) {
            return false;
        }
        balance += amount;
        transactionCount++;
        return true;
    }

    // Withdraw. Checks the PIN, the amount, the balance and the daily limit first.
    public boolean withdraw(double amount, String pin) {
        if (!this.pin.equals(pin)) {
            return false;
        }
        if (!isValidAmount(amount)) {
            return false;
        }
        if (amount > balance) {
            return false;
        }
        if (withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }
        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;
        return true;
    }

    // Transfers money to another wallet by reusing withdraw() on this wallet and deposit() on the receiver
    public boolean transfer(MoMoWallet to, double amount, String pin) {
        if (to == null || to == this) {
            return false;
        }
        // withdraw() checks the PIN, amount, balance and daily limit
        if (!withdraw(amount, pin)) {
            return false;
        }
        // The amount was already checked by withdraw(), so this deposit will succeed
        return to.deposit(amount);
    }

    // Changes the PIN. The old PIN must be correct and the new PIN must be 4 digits.
    public boolean changePin(String oldPin, String newPin) {
        if (!this.pin.equals(oldPin)) {
            return false;
        }
        if (!isValidPin(newPin)) {
            return false;
        }
        this.pin = newPin;
        return true;
    }

    // Getters only: there is no setBalance() and no getPin()
    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    // Shows the first 3 and last 3 digits, e.g. 0241234567 becomes 024****567
    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    }

    //ToString method to display the wallet information in a readable format
    @Override
    public String toString() {
        return String.format(Locale.US, "%s (%s): GHS %.2f", ownerName, getMaskedPhone(), balance);
    }

    //Private helper 
    private static boolean isValidPhone(String phone) {
        if (phone == null || phone.length() != 10 || phone.charAt(0) != '0') {
            return false;
        }
        return allDigits(phone);
    }

    private static boolean isValidPin(String pin) {
        return pin != null && pin.length() == 4 && allDigits(pin);
    }

    private static boolean allDigits(String text) {
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c < '0' || c > '9') {
                return false;
            }
        }
        return true;
    }

    // Rejects 0, negative numbers, NaN (not a number) and infinity
    private static boolean isValidAmount(double amount) {
        return amount > 0 && !Double.isInfinite(amount);
    }
}