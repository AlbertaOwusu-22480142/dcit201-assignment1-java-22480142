# DCIT 201 Assignment 1 (Java)

Name: Alberta Abena Dentaa Owusu  
Student ID: 22480142  
Repository: https://github.com/AlbertaOwusu-22480142/dcit201-assignment1-java-22480142.git
## How to Run

### Question 1: Encapsulation

```
cd q1-encapsulation
javac *.java
java WalletTest
```

## Question 1: Encapsulation

### Output

```
Deposit GHS 1000: true
Deposit GHS 0: false
Alberta's balance: GHS 1000.0
Wrong PIN withdrawal: false
Correct PIN withdrawal: true
Alberta's balance: GHS 800.0
Transfer GHS 300 to Celine: true
Alberta's balance: GHS 500.0
Celine's balance: GHS 300.0
Withdraw GHS 1000: false
Withdraw GHS 4500: true
Withdraw GHS 1 more: false
Change PIN: true
Old PIN withdrawal: false
New PIN withdrawal: true
Invalid phone number rejected: Invalid phone number
Transfer to null: false
Transfer to same wallet: false

--- FINAL WALLET DETAILS ---
Alberta Owusu (024****001): GHS 1000.00
Celine Asare (024****002): GHS 200.00
Alberta's transactions: 5
Celine's transactions: 2
```

### Answer

**Why is there no `setBalance()` method?**  
There is no `setBalance()` method because the balance should not be changed directly from outside the class. Instead, the balance is updated through controlled methods such as `deposit()`, `withdraw()` and `transfer()`. This protects the wallet from unauthorized  changes.

**Why is there no `getPin()` method?**  
There is no `getPin()` method because the PIN is confidential information. Allowing other classes to retrieve it would expose the user's security credentials. The PIN is therefore kept private and is only checked internally when a transaction is performed.

**What could go wrong if balance were public?**  
If the balance were public, other classes could change it directly without following the wallet's rules. For example, someone could increase their balance without depositing money or set it to a negative amount. This would compromise the security and reliability of the wallet.

## Question 2: Inheritance

### How to Run

```
cd q2-inheritance
javac *.java
java VehicleTest
```

### Output

```
Reg: GW-4821-26 | Capacity: 14 | Route: Circle - Madina
Fare for 20 km: GHS 21.0

Reg: GR-2156-25 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 40.8

Reg: GT-7392-24 | Capacity: 50 | Company: VIP Jeoun
Fare for 20 km: GHS 65.0

Reg: AS-6048-26 | Capacity: 30 | Company: STC | Wi-Fi: Yes
Fare for 20 km: GHS 120.0

Trotro registration: GW-4821-26
Taxi capacity: 4
Bus company: VIP Jeoun
```

### Class Hierarchy

```
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

### Overriding getRegistrationNumber() in Taxi

```
Taxi.java:26: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
        public String getRegistrationNumber() {
                      ^
  overridden method is final
1 error
```

The error occurs because `getRegistrationNumber()` is declared `final` in `Vehicle`. A final method is inherited by subclasses but cannot be overridden, so every vehicle returns its registration number the same way.

## Question 3: Polymorphism

### How to Run

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Output

```
S001 | Akosua Frimpong | Salaried | GHS 4000.0
H002 | Kwame Asante | Hourly | GHS 3500.0
C003 | Abigail Tetteh | Commission | GHS 2500.0
I004 | Daniel Quaye | Intern | GHS 1200.0
Total payroll: GHS 11200.0
Default bonus: GHS 400.0
15% bonus: GHS 600.0
Akosua Frimpong is on a fixed amount
Kwame Asante worked 170.0 hours
Abigail Tetteh sold GHS 20000.0
Daniel Quaye is on a fixed amount
```

### Answer

Compile-time polymorphism is shown by the two `calculateBonus` methods in `Payroll`. They have the same name but different parameters, and the compiler chooses one based on the arguments.

Run-time polymorphism is shown when `calculatePay()`, `getRole()` and `toString()` are called on items in the `Employee[]` array.

Each employee prints the correct role because Java uses the object's actual type at run time, not the array type.

## Question 4: Abstraction

### How to Run

```
cd q4-abstraction
javac *.java
java NotificationTest
```

### Output

```
SMS to 0240000001: Lectures begin on Monday. (GHS 0.05)
Email to student@st.ug.edu.gh: Your assignment results are no... (GHS 0.0)
Push to tok_abc12345: Quiz starts at 10am. (GHS 0.0)
Failed: invalid SMS recipient 12345
Failed: invalid Email recipient student.com
Failed: invalid Push recipient abc123
SMS to 0240000002: Reminder: all students must su... (GHS 0.1)
Total cost: GHS 0.15
SMS to 0240000001 scheduled for 2027-01-05 09:00
Email to student@st.ug.edu.gh scheduled for 2027-01-05 09:00
SMS to 0240000002 scheduled for 2027-01-05 09:00
```

### Answer

```
NotificationTest.java:8: error: Notification is abstract; cannot be instantiated
        new Notification("0240000001", "Hi");
        ^
1 error
```

The error occurs because `Notification` is an abstract class, so an object cannot be created directly from it. It has methods without a body, which each subclass must provide.

`Notification` is an abstract class because every channel shares the same fields, constructor and `send()` method. `Schedulable` is an interface because it describes an ability that only some channels have. SMS and email can be scheduled, but push notifications cannot.

## AI Use

I used ChatGPT and Claude to explain concepts,correct my grammer, check my Q1,Q2,Q3,Q4 code, and help with errors, testing and Git. 