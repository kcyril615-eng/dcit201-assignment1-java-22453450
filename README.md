# dcit201-assignment1-java-22453450
a. **Full name:** Cyr Xornam Awayiga  
   **Student ID:** 22453450
b. **Repository:** https://github.com/kcyril615-eng/dcit201-assignment1-java-22453450

## How to run

```bash
cd q1-encapsulation
javac *.java
java WalletTest

cd ../q2-inheritance
javac *.java
java VehicleTest

cd ../q3-polymorphism
javac *.java
java PayrollTest

cd ../q4-abstraction
javac *.java
java NotificationTest
```

## Question 1 output

```text
--- Deposits ---
Deposit 6000 to Simpson (should be true): true
Deposit -50 to Simpson (should be false): false
Deposit 0 to Simpson (should be false): false

--- Withdrawals ---
Withdraw 500 with wrong PIN (should be false): false
Withdraw 1000 with right PIN (should be true): true
Simpson balance now: 5000.0

--- Transfers ---
Simpson sends 500 to Theo (should be true): true
Simpson sends 100 to himself (should be false): false
Simpson sends 100 to null (should be false): false
Simpson balance now: 4500.0
Theo balance now: 500.0

--- Withdraw problems ---
Withdraw 10000, more than balance (should be false): false
Withdraw 4000, breaks daily limit (should be false): false

--- Change PIN ---
Change PIN with wrong old PIN (should be false): false
Change PIN to 12, too short (should be false): false
Change PIN correctly (should be true): true
Withdraw 200 with old PIN (should be false): false
Withdraw 200 with new PIN (should be true): true

--- Bad wallets ---
Caught bad phone number: Phone number must be 10 digits starting with 0
Caught bad PIN: PIN must be exactly 4 digits

--- Transactions ---
Simpson transactions: 4
Theo transactions: 1

--- Final wallets ---
Simpson (024****567): GHS 4300.00
Theo (020****543): GHS 500.00
```

### Why no `setBalance()` or `getPin()`?

There is no `setBalance()` or `getPin()` because balance and PIN are protected by encapsulation. They can only be changed through validated methods. If `balance` were public, any code could assign it a negative or invalid value, bypass the withdrawal rules and daily limit, and make the wallet inconsistent.

## Question 2 output

```text
Reg: GR-1234-24 | Capacity: 15 | Route: Circle to Madina | Fare: GHS 21.00
Reg: GT-2222-20 | Capacity: 4 | A/C: Yes | Fare: GHS 45.60
Reg: IC-3000-25 | Capacity: 45 | Company: Metro Express | Fare: GHS 50.00
Reg: VIP-4000-26 | Capacity: 32 | Company: Royal Coaches | Wi-Fi: Yes | Fare: GHS 90.00
```

### Class hierarchy

```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

Attempting to override `getRegistrationNumber()` in `Taxi` produces:

```text
Taxi.java: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
  overridden method is final
```

It cannot be overridden because `Vehicle` declares `getRegistrationNumber()` with `final`.

## Question 3 output

```text
EMP001 | Ama Mensah | Salaried | Pay: GHS 3500.00
EMP002 | Kojo Asante | Hourly | Pay: GHS 4375.00
EMP003 | Esi Doe | Commission | Pay: GHS 3700.00
INT001 | Yaw Boateng | Intern | Pay: GHS 1200.00
Total payroll: GHS 12775.00
10% bonus for Esi: GHS 370.00
12% bonus for Esi: GHS 444.00
Ama Mensah receives a fixed amount
Kojo Asante worked 170.0 hours
Esi Doe sold GHS 30000.00
Yaw Boateng receives a fixed amount
```

### Polymorphism

Compile-time polymorphism appears in overloaded `calculateBonus(Employee)` and `calculateBonus(Employee, double)` methods. Run-time polymorphism appears because `Employee[]` objects dispatch `calculatePay()` and `getRole()` to their actual subclass implementations. `toString()` is therefore correct for each employee even though the array is declared as `Employee[]`.

## Question 4 output

```text
SMS to 0241234567: Exam registration closes tomor... | Cost: GHS 0.05
Email to student@ug.edu.gh: The faculty meeting has been r... | Cost: GHS 0.00
Push to tok_abcdefghij: Your assignment submission was... | Cost: GHS 0.00
FAILED: Invalid recipient
SMS to 0507654321: This is a deliberately long me... | Cost: GHS 0.10
Total valid notification cost: GHS 0.15
Scheduled SMS for 2026-12-30 09:00 to 0241234567
Scheduled Email for 2026-12-30 09:00 to student@ug.edu.gh
Scheduled SMS for 2026-12-30 09:00 to 0507654321
```

Attempting `new Notification(...)` in `main` produces:

```text
Notification.java: error: Notification is abstract; cannot be instantiated
```

`Notification` is abstract because it represents a general notification and leaves channel behavior to subclasses. `Schedulable` is an interface because scheduling is a capability that only some notifications implement.
