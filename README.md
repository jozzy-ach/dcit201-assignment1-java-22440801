# dcit201-assignment1-java-22440801

**Full name:** Acheampong Jozzy Akua  
**Student ID:** 22440801  
**Public repository:** https://github.com/jozzy-ach/dcit201-assignment1-java-22440801

## Question 1: Encapsulation

### Run

```powershell
cd q1-encapsulation
javac *.java
java WalletTest
```

### Output

```text
Valid deposit: true
Invalid deposit: false
Wrong-PIN withdrawal: false
Successful withdrawal: true
Transfer: true
Withdrawal larger than balance: false
Withdrawal breaking daily limit: false
PIN change: true
Invalid phone caught: Phone number must be 10 digits starting with 0.

Ama: Ama Mensah (024****567): GHS 1000.00
Kojo: Kojo Boateng (050****321): GHS 200.00
```

### Encapsulation explanation

The `MoMoWallet` class has no `setBalance()` and no `getPin()` because the balance and PIN must not be changed or read directly from outside the class. `setBalance()` would allow code to replace the balance without applying the wallet's deposit, withdrawal and limit rules. `getPin()` would expose the secret PIN. Instead, deposit and withdrawal methods validate operations, `changePin()` validates both PIN values, and the PIN is never returned.

If `balance` were public, any other class could assign an invalid value, including a negative balance or an arbitrary amount. It could bypass the balance check, PIN verification and daily limit, corrupt transaction records, and make wallet behavior unsafe and difficult to audit.

## Question 2: Inheritance

### Run

```powershell
cd q2-inheritance
javac *.java
java VehicleTest
```

### Output

```text
Reg: GR-1234-24 | Capacity: 15 | Route: Circle-Madina | Fare for 20 km: GHS 18.50
Reg: GR-5678-25 | Capacity: 4 | A/C: Yes | Fare for 20 km: GHS 45.60
Reg: GT-4321-26 | Capacity: 45 | Company: STC | Fare for 20 km: GHS 130.00
Reg: GT-8765-27 | Capacity: 50 | Company: VIP Express | Wi-Fi: Yes | Fare for 20 km: GHS 225.00
```

### Class hierarchy

```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

### Final method override attempt

Trying to override `getRegistrationNumber()` in `Taxi` produces the following compiler error:

```text
error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
  public String getRegistrationNumber() {
                ^
  overridden method is final
1 error
```

The `getRegistrationNumber()` method is declared `public final` in `Vehicle`, so subclasses cannot override or replace it. This protects the final registration-number behavior and allows the subclasses to inherit it directly.

## Question 3: Polymorphism

### Run

```powershell
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Output

```text
STF001 | Ama Mensah | Salaried | Pay: GHS 3500.00
STF002 | Kojo Boateng | Hourly | Pay: GHS 5250.00
STF003 | Akua Owusu | Commission | Pay: GHS 3100.00
STF004 | Yaw Asare | Intern | Pay: GHS 1200.00
Total payroll: GHS 13050.00
10% bonus for Kojo: GHS 525.00
15% bonus for Kojo: GHS 787.50
Ama Mensah receives a fixed amount.
Kojo Boateng worked 170.0 hours.
Akua Owusu sold GHS 12000.00.
Yaw Asare receives a fixed amount.
```

### Polymorphism explanation

Compile-time polymorphism appears in `Payroll` as method overloading: `calculateBonus(Employee e)` and `calculateBonus(Employee e, double percent)` have the same name but different parameter lists.

Run-time polymorphism appears where an `Employee[]` contains subclass objects. Each call to `calculatePay()` or `getRole()` is dispatched to the most specific override in the object's actual class, even though the array and each loop variable are typed as `Employee`. This is why `toString()` prints the correct role and pay for salaried, hourly, commission and intern objects. The `instanceof` pattern matching in `Payroll.describe()` also reveals the actual employee type to provide subtype-specific information.

## Question 4: Abstraction

### Run

```powershell
cd q4-abstraction
javac *.java
java NotificationTest
```

### Output

```text
SMS to 0241234567: Lecture starts at 9 AM. | Cost: GHS 0.05
Email to ama@example.com: Submit the report today. | Cost: GHS 0.00
Push to tok_device1234: New campus notice. | Cost: GHS 0.00
FAILED: Invalid recipient for SMS
SMS to 0507654321: This is a long SMS message con... | Cost: GHS 0.10
Total cost: GHS 0.15
Scheduled SMS to 0241234567 at 2026-12-27 08:30
Scheduled Email to ama@example.com at 2026-12-27 08:30
Scheduled SMS to 0507654321 at 2026-12-27 08:30
```

### Abstract class instantiation attempt

Trying to instantiate `Notification` directly in `main`:

```java
new Notification("0241234567", "Hello");
```

produces this compiler error:

```text
AbstractNotificationTest.java:3: error: Notification is abstract; cannot be instantiated
        new Notification("0241234567", "Hello");
        ^
1 error
```

`Notification` is an abstract class because it represents a general notification and defines a shared send workflow and fields, while still requiring subclasses to implement channel-specific behavior. `Schedulable` is an interface because scheduling is an optional capability: SMS and email implement it, while push notification does not.

## AI tool statement

GitHub Copilot was used to generate and review the Java code and README for Questions 1, 2, 3 and 4. I am responsible for checking that the code, comments and output match the assignment.
