# DCIT 201 Assignment 1 - Java

Samuel Opoku Acheampong | 22472219

[GitHub repository](https://github.com/sammie-py/dcit201-assignment1-java-22472219)

Run each block from the main project folder using JDK 21.

## Q1 - Encapsulation

```powershell
cd q1-encapsulation
javac *.java
java WalletTest
cd ..
```

### Output

```text
Zero deposit: false
Negative deposit: false
Deposit GHS 6000 for the semester: true
Wrong PIN: false
Zero withdrawal: false
Cash out GHS 200 at Legon: true
Missing receiver: false
Transfer to self: false
Send Samuel GHS 100 for printing: true
Samuel tries to withdraw GHS 150: false
GHS 4701 would take today's total to GHS 5001: false
Incorrect old PIN: false
Non-numeric new PIN: false
Change PIN: true
Use old PIN: false
Reach exactly GHS 5000 with new PIN: true
Transfer above daily limit: false
Invalid phone number
Invalid PIN
Transactions: Barbara = 4, Samuel = 1
Barbara Bondzewa Turkson (059****247): GHS 1000.00
Samuel Opoku Acheampong (053****706): GHS 100.00
```

### Why there is no `setBalance()` or `getPin()`

The reason the class has no `setBalance()` method is that it could let someone add money without making a deposit. The person could also change the balance without updating the transaction count. If `balance` were public, other classes could directly change it without following the deposit and withdrawal rules.

Also, a `getPin()` method would expose the PIN needed for withdrawals.

## Q2 - Inheritance

```powershell
cd q2-inheritance
javac *.java
java VehicleTest
cd ..
```

### Output

```text
Reg: GT-2041-23 | Capacity: 15 | Route: Madina - Legon - Circle | 20 km: GHS 19.00
Reg: GW-3125-22 | Capacity: 4 | A/C: Yes | 20 km: GHS 48.00
Reg: GW-3126-22 | Capacity: 4 | A/C: No | 20 km: GHS 40.00
Reg: AS-4412-24 | Capacity: 45 | Company: Adinkra Express | 20 km: GHS 50.00
Reg: AS-5160-24 | Capacity: 30 | Company: Adinkra Express | Wi-Fi: Yes | 20 km: GHS 75.00
```

### Inheritance hierarchy

```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

### Attempting to override a final method

I temporarily added the following method in `Taxi.java`:

```java
@Override
public String getRegistrationNumber() {
    return super.getRegistrationNumber();
}
```

The compiler produced this error:

```text
Taxi.java:25: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

The error occurs because `getRegistrationNumber()` is declared `final` in the `Vehicle` class. A subclass can inherit a final method but cannot override it. I removed the temporary method after recording the error.

## Q3 - Polymorphism

```powershell
cd q3-polymorphism
javac *.java
java PayrollTest
cd ..
```

### Output

```text
CS01 | Samuel Owusu | Salaried | GHS 4500.00
Samuel Owusu receives a fixed amount.
CS02 | Nana Antwi | Hourly | GHS 3500.00
Nana Antwi worked 170.0 hours.
CS03 | Precious Boateng | Commission | GHS 2400.00
Precious Boateng sold GHS 8000.00 worth of goods.
CS04 | Nii Quaye | Intern | GHS 1200.00
Nii Quaye receives a fixed amount.
Total payroll: GHS 11600.00
Nana Antwi's 10% bonus: GHS 350.00
Nana Antwi's 15% bonus: GHS 525.00
```

### Compile-time polymorphism

The two overloaded `calculateBonus()` methods in `Payroll` demonstrate compile-time polymorphism. Java chooses the method according to whether a percentage argument is supplied.

### Runtime polymorphism

The `Employee[]` array holds different employee objects. When `toString()` calls `getRole()` and `calculatePay()`, Java uses the overridden methods belonging to the actual object at runtime. That is why Nana Antwi prints as `Hourly` and earns overtime for 10 of the 170 hours, while the other employees show their own roles and pay.

## Q4 - Abstraction

```powershell
cd q4-abstraction
javac *.java
java NotificationTest
cd ..
```

### Output

```text
SMS to 0241160958 | DCIT 201 tutorials are on Mond... | GHS 0.05
SMS to 0204567890 | Guys, please don't forget we h... | GHS 0.10
Email to preciousbaah05@st.ug.edu.gh | Check Sakai for the lab sheet. | GHS 0.00
Push to tok_DCIT201UG | The class is at NNB3. | GHS 0.00
SMS failed: invalid recipient 24023
Email failed: invalid recipient collins.mensah@ug
Push failed: invalid recipient tok_ug
Total cost: GHS 0.15
SMS will be sent to 0241160958 on Monday at 7:30 am
SMS will be sent to 0204567890 on Monday at 7:30 am
Email will be sent to preciousbaah05@st.ug.edu.gh on Monday at 7:30 am
```

### Attempting to instantiate an abstract class

Creating a `Notification` directly in `main` gave this error:

```text
NotificationTest.java:17: error: Notification is abstract; cannot be instantiated
        new Notification("0241234567", "Tutorial reminder");
        ^
1 error
```

`Notification` is abstract because it shares the recipient, message and `send()` method but leaves the channel, validation and cost to each subclass. `Schedulable` is an interface because only SMS and email need `schedule()`. Push notifications can still use `send()` without implementing `Schedulable`.

## AI use

First, I used Chatgpt to explain the concept in each question, for instance, encapsulation and inheritance and asked it to give me practical applications of it.
Then I used that as a guide to finish my work. After completing it, I had chatgpt verify if I reached the requirement before committing.
Whenever I get stuck, I ask assistance from chatgpt using the eli5 prompt and also practical examples that will make me understand the concept better.
