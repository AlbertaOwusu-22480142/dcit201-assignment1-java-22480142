# DCIT 201 Assignment 1 (Java)

Name: Alberta Abena Dentaa Owusu  
Student ID: 22480142  
Repository:https://github.com/AlbertaOwusu-22480142/dcit201-assignment1-java-22480142.git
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

## AI Use

I used ChatGPT and Claude to explain Java concepts, check my code, and help with grammer, errors and Github. 