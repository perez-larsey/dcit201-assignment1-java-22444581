# DCIT 201 Assignment 1: Java

**Full name:** Tsakele-Larsey Perez Nii Nai
**Student ID:** 22444581
**Repository:** https://github.com/perez-larsey/dcit201-assignment1-java-22444581

Each question is in its own folder: `q1-encapsulation`, `q2-inheritance`, `q3-polymorphism` and `q4-abstraction`.

## Requirements

- Java 16 or newer (Question 3 and Question 4 use pattern matching with `instanceof`). I tested with Java 21.
- A terminal (PowerShell on Windows, or Terminal on macOS and Linux).

To run any question, open a terminal in its folder, compile the `.java` files with `javac`, then run the main class with `java`. Leave off the `.java` or `.class` extension when you run it.

---

## Question 1: Encapsulation (Mobile Money Wallet)

### How to run

```
cd q1-encapsulation
javac MoMoWallet.java MoMoWalletTest.java
java MoMoWalletTest

javac MoMoWallet.java WalletTest.java
java WalletTest
```

`MoMoWallet.java` has no `main` method, so it doesn't print anything on its own. It's tested by `MoMoWalletTest` and used by `WalletTest`.

### Output of MoMoWalletTest

```
=== Constructor ===
PASS: valid wallet is created
PASS: new wallet starts with balance 0
PASS: phone not starting with 0 is rejected
PASS: phone with 9 digits is rejected
PASS: phone with 11 digits is rejected
PASS: phone with letters is rejected
PASS: PIN with 3 digits is rejected
PASS: PIN with 5 digits is rejected
PASS: PIN with letters is rejected

=== Deposit ===
PASS: deposit of 1500 succeeds
PASS: balance is 1500 after deposit
PASS: deposit of 0 is rejected
PASS: negative deposit is rejected
PASS: balance unchanged by rejected deposits
PASS: only the successful deposit is counted

=== Withdraw and daily limit ===
PASS: withdraw with wrong PIN is rejected
PASS: withdraw of 0 is rejected
PASS: negative withdrawal is rejected
PASS: withdraw more than balance is rejected
PASS: valid withdrawal of 500 succeeds
PASS: balance is 1000 after withdrawing 500
PASS: 2 transactions so far (deposit + withdrawal)
PASS: withdrawal that goes over DAILY_LIMIT is rejected
PASS: withdrawal that reaches DAILY_LIMIT exactly succeeds
PASS: balance is 6500 after the two withdrawals
PASS: any further withdrawal today is rejected
PASS: 4 successful transactions in total

=== Transfer ===
PASS: transfer to null receiver is rejected
PASS: transfer to the same wallet is rejected
PASS: transfer with wrong PIN is rejected
PASS: transfer of 0 is rejected
PASS: transfer more than balance is rejected
PASS: valid transfer of 1000 succeeds
PASS: sender balance is 12000 after transfer
PASS: receiver balance is 1000 after transfer
PASS: transfer counts as one sender transaction
PASS: receiver's deposit counts as one transaction
PASS: transfer that breaks the daily limit is rejected
PASS: balances unchanged by rejected transfer

=== Change PIN ===
PASS: change PIN with wrong old PIN is rejected
PASS: new PIN with 3 digits is rejected
PASS: new PIN with letters is rejected
PASS: valid PIN change succeeds
PASS: withdraw with the old PIN now fails
PASS: withdraw with the new PIN works
PASS: balance is 400 after withdrawal

=== Getters and toString ===
PASS: getOwnerName() returns the owner
PASS: getPhoneNumber() returns the full number
PASS: getMaskedPhone() returns 024****567
PASS: getBalance() returns 1200.0
PASS: getTransactionCount() returns 1
PASS: toString() matches the required format
toString() output: Ama Mensah (024****567): GHS 1200.00

=== Encapsulation ===
PASS: getPin() does not exist
PASS: setBalance() does not exist
PASS: DAILY_LIMIT is 5000.0
PASS: balance field is private
PASS: pin field is private
PASS: withdrawnToday field is private
PASS: transactionCount field is private
PASS: phoneNumber field is private and final

Passed: 60   Failed: 0
```

### Output of WalletTest

```
=== Deposits ===
Valid deposit of 2000 into Tina's wallet: SUCCESS
Invalid deposit of -100 into Tina's wallet: REJECTED

=== Withdrawals ===
Withdrawal of 300 with a wrong PIN: REJECTED
Successful withdrawal of 300 with the correct PIN: SUCCESS

=== Transfer ===
Transfer of 500 from Tina to Letsa: SUCCESS

=== Withdrawal larger than the balance ===
Letsa withdraws 1000 with a balance of 500: REJECTED

=== Withdrawal that breaks the daily limit ===
Tina withdraws 4900 (800 already out today, limit 5000): REJECTED

=== PIN change ===
Change Tina's PIN from 9810 to 5678: SUCCESS
Withdrawal of 100 with the old PIN: REJECTED
Withdrawal of 100 with the new PIN: SUCCESS

=== Invalid phone number ===
Caught: Phone number must be 10 digits starting with 0.

=== Final wallet details ===
Tina Sabrina (024****910): GHS 11100.00 | transactions: 5
Letsa Polly (056****801): GHS 500.00 | transactions: 1
```

### Why MoMoWallet is encapsulated

I kept all the fields private, so other code can't change them directly.

**No setBalance():** If there was a setter, any code could set the balance to whatever it wanted, like 1000000 with no deposit, or -500. Right now the balance only changes through deposit(), withdraw() and transfer(), and those check the rules first.

**No getPin():** The PIN is a secret, so I didn't add a way to read it. withdraw() and changePin() check the PIN inside the class, and outside code only gets true or false back.

**If balance was public:** Someone could write `wallet.balance = 1000000;` and get free money. They could also set it to a negative number. The transaction count and the daily limit would stop matching what really happened. Java also won't compile that code once balance is private, which is the point.

---

## Question 2: Inheritance (Vehicles)

### How to run

```
cd q2-inheritance
javac Vehicle.java Trotro.java Taxi.java IntercityBus.java VipBus.java VehicleTest.java
java VehicleTest
```

Only `VehicleTest` has a `main` method, so it's the only class you run.

### Output of VehicleTest

```
=== Vehicle ===
PASS: getRegistrationNumber() returns the registration
PASS: getCapacity() returns 15
PASS: calculateFare(10) is 5.0 + 1.50 x 10 = 20.0
PASS: getDetails() shows reg and capacity
PASS: RATE_PER_KM is 1.50

=== Trotro ===
PASS: Trotro is a Vehicle
PASS: calculateFare(10) is 2.0 + 0.80 x 10 = 10.0
PASS: getDetails() adds the route
PASS: getRoute() returns the route

=== Taxi ===
PASS: taxi capacity is always 4
PASS: taxi without A/C: fare is 5.0 + 15 = 20.0
PASS: taxi with A/C: fare is 20% higher (24.0)
PASS: getDetails() shows A/C: No
PASS: getDetails() shows A/C: Yes
PASS: isAirConditioned() is true for the A/C taxi

=== IntercityBus ===
PASS: getCompany() returns STC
PASS: fare uses the normal Vehicle formula: 10.0 + 15 = 25.0
PASS: getDetails() adds the company
PASS: IntercityBus does not override calculateFare()
PASS: IntercityBus overrides getDetails()

=== VipBus ===
PASS: VipBus is an IntercityBus
PASS: VipBus fare is 1.5 x 25.0 = 37.5
PASS: getCompany() works through VipBus
PASS: getDetails() shows Wi-Fi: Yes
PASS: getDetails() shows Wi-Fi: No
PASS: hasWifi() is true for the Wi-Fi bus

=== Polymorphism: one array, different fares ===
PASS: fleet[0] fare for 10 km is 20.0
PASS: fleet[1] fare for 10 km is 10.0
PASS: fleet[2] fare for 10 km is 24.0
PASS: fleet[3] fare for 10 km is 25.0
PASS: fleet[4] fare for 10 km is 37.5

Reg: GR-1234-24 | Capacity: 15 | fare for 10 km: 20.0
Reg: GT-1111-24 | Capacity: 15 | Route: Circle - Kaneshie | fare for 10 km: 10.0
Reg: GE-3333-24 | Capacity: 4 | A/C: Yes | fare for 10 km: 24.0
Reg: GB-4444-24 | Capacity: 50 | Company: STC | fare for 10 km: 25.0
Reg: GV-5555-24 | Capacity: 40 | Company: OA | Wi-Fi: Yes | fare for 10 km: 37.5

=== Rules ===
PASS: getRegistrationNumber() is final
PASS: registrationNumber field is private
PASS: capacity field is private
PASS: baseFare field is protected
PASS: Trotro overrides calculateFare()
PASS: Taxi overrides calculateFare()
PASS: VipBus overrides calculateFare()

Passed: 38   Failed: 0
```

### Class hierarchy

```
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

### Trying to override getRegistrationNumber() in Taxi

I tried to override `getRegistrationNumber()` in `Taxi` to add a prefix to the registration number. The compiler stopped me:

```
Taxi.java:17: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

The reason is that I marked `getRegistrationNumber()` as `final` in `Vehicle`. A `final` method can't be changed by a subclass. I did this on purpose: the registration number is an identity, so every vehicle should report it the same way. If a subclass could change it, the same car could show different numbers depending on which class it came from.

To get the same result without breaking the rule, `Taxi` can add its own method, such as `getDisplayName()`, that builds on the final one.

---

## Question 3: Polymorphism (Staff Payroll)

### How to run

```
cd q3-polymorphism
javac Employee.java HourlyEmployee.java CommissionEmployee.java Intern.java Payroll.java PayrollTest.java
java PayrollTest
```

### Output of PayrollTest

```
=== Employees ===
S001 | Kim Berry | Salaried | GHS 3000.00
H001 | Tilly Green | Hourly | GHS 3500.00
C001 | Sol Kish | Commission | GHS 1400.00
I001 | Lilly Hathe | Intern | GHS 1200.00

=== Total payroll ===
GHS 9100.00

=== Bonus for Tilly Green ===
10% bonus, calculateBonus(e): GHS 350.00
15% bonus, calculateBonus(e, 15): GHS 525.00

=== Describe ===
Kim Berry is on a fixed amount of GHS 3000.00.
Tilly Green worked 170 hours.
Sol Kish sold GHS 8000.00 worth of goods.
Lilly Hathe is on a fixed amount of GHS 1200.00.
```

### Where the polymorphism is

**Compile-time polymorphism (overloading):** `calculateBonus(Employee e)` and `calculateBonus(Employee e, double percent)` have the same name and different parameter lists. The compiler picks the right one from the number of arguments when it compiles the code.

**Run-time polymorphism (overriding):** `calculatePay()`, `getRole()` and `toString()` are overridden in the subclasses. Java decides which version to run while the program is running, based on the real class of each object.

### Why each employee prints the right role

The array is typed as `Employee[]`, but each object in it is really an `HourlyEmployee`, a `CommissionEmployee`, and so on. `toString()` is written in `Employee` and calls `getRole()`. When it runs on an `HourlyEmployee`, Java looks up the object's real class and runs `HourlyEmployee.getRole()`. The array type only decides which methods the compiler will accept. It doesn't decide which version of a method runs.

### A note on describe()

`describe()` checks each object's type with `instanceof`. That works, but it's not really polymorphism. A more polymorphic design would give each class its own `describe()` method.

---

## Question 4: Abstraction (Student Notification Service)

### How to run

```
cd q4-abstraction
javac Notification.java Schedulable.java SmsNotification.java EmailNotification.java PushNotification.java NotificationService.java NotificationTest.java
java NotificationTest
```

### Output of NotificationTest

```
=== Send all ===
SMS | 0551234567 | Your exam timetable is ready. ... | GHS 0.05
SMS | 0548904499 | Reminder: fee payment closes o... | GHS 0.10
FAILED | SMS | invalid recipient: 029888902
Email | student@ug.edu.gh | Your results are now out. | GHS 0.00
Push | tok_abc123456789 | Library books are due tomorrow... | GHS 0.00
Total cost of valid notifications: GHS 0.15

=== Schedule all ===
SMS to 0551234567 scheduled for 2027-01-05 09:00
SMS to 0548904499 scheduled for 2027-01-05 09:00
Email to student@ug.edu.gh scheduled for 2027-01-05 09:00
```

### Trying new Notification(...) in main

I tried `new Notification(...)` in a scratch file, and the compiler gave this error:

```
TryAbstract.java:6: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hello");
                         ^
1 error
```

### Why Notification is an abstract class and Schedulable is an interface

**Why Notification is an abstract class:** It has fields (`recipient`, `message`) and a shared `send()` method, so it's a partly-built base class that subclasses finish. Its three abstract methods have no bodies, so an object of this class would be incomplete, and Java won't let you create one.

**Why Schedulable is an interface:** Being schedulable is a capability, not a kind of notification. `SmsNotification` and `EmailNotification` both implement it, but `PushNotification` doesn't. Java lets a class extend only one class, but it can implement many interfaces, and an interface can be shared by classes that have no common parent. An interface also has no instance fields, so it can't hold a recipient or message the way `Notification` does.

---

## AI use

Yes, I used an AI tool: Claude, an AI assistant made by Anthropic. I used it to:

- write the first drafts of the Java code and test programs for all four questions,
- explain compiler errors and help me fix problems running the programs in my editor and terminal,
- draft the explanations in this README, which I then edited.

I compiled and ran every program myself, and I checked the outputs against the requirements before submitting.