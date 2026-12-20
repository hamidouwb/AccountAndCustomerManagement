# Account and Customer Management

A small Java model of a bank's back office. You can create customers, open checking and savings accounts for them, charge fees, add interest, and close accounts or customers. When you close one, everything that belongs to it is cleaned up too.

The project is plain Java with no frameworks. It's built to show the four pillars of object-oriented design: abstraction, inheritance, polymorphism and encapsulation.

## What it does

- **Customers** are either a `Person` or a `Company`. Each gets a unique ID that starts at 2,000,000 and goes up by 7.
- **Accounts** are either a `CheckingAccount` or a `SavingsAccount`. Each gets a unique ID that starts at 1,000 and goes up by 5.
- **Deposits and withdrawals:** a checking account can go overdrawn. A savings account refuses a withdrawal larger than its balance and returns 0.
- **Interest:** a savings account adds `balance × rate / 100`.
- **Check numbers:** each checking account numbers its own checks from 1.
- **Fees:** a person pays the fee on every account. A company pays the fee on checking accounts and double the fee on savings accounts.
- **Clean removal:** closing a customer also closes all of their accounts. Closing an account removes it from the bank and from its owner.

## Architecture

The code is split into two packages:

| Package | What's in it |
|---|---|
| `com.hamidouwb.models` | The domain: `Customer` and `Account`, and the classes that extend them |
| `com.hamidouwb.controller` | `AccountController`, the single entry point for creating and removing customers and accounts |

```mermaid
classDiagram
    direction TB
    AccountController "customers" o-- "0..*" Customer
    AccountController "accounts" o-- "0..*" Account
    Customer "accounts" o-- "0..*" Account
    Account <|-- SavingsAccount
    Account <|-- CheckingAccount
    Customer <|-- Person
    Customer <|-- Company

    class AccountController {
        +createCustomer(name, address, type) Customer
        +createAccount(customer, type) Account
        +removeCustomer(customer) void
        +removeAccount(account) void
    }
    class Account {
        <<abstract>>
        #double balance
        +withdraw(amount) double
        +deposit(amount) void
        +correctBalance(amount) void
    }
    class Customer {
        <<abstract>>
        +addAccount(account) void
        +removeAccount(account) void
        +chargeAllAccounts(amount)* void
    }
    class SavingsAccount {
        +addInterest() void
    }
    class CheckingAccount {
        +getNextCheckNumber() int
    }
```

The full diagram, with every field and method, is in [`docs/uml.mmd`](docs/uml.mmd).

### Design decisions

- **`Customer` and `Account` are abstract.** You can't create a plain customer or account, only a specific kind. `chargeAllAccounts` is abstract too, so every kind of customer has to define its own fee rule.
- **The controller keeps two lists.** `AccountController` holds every customer and every account in the bank, and each customer also holds a list of their own accounts. The create and remove methods keep both lists in step, so an account never exists in one place but not the other.
- **IDs come from static counters.** Each new object takes the next value from a counter that all instances share. The ID itself is `final`, so it can't change after the object is created.
- **Unknown types are rejected.** If `createCustomer` or `createAccount` gets a type it doesn't recognise, it returns `null` and adds nothing to either list.

## Requirements

- JDK 27
- Maven

## Build

```bash
mvn compile
```

## How to use it

Everything goes through `AccountController`. Customer types are `"person"` and `"company"`. Account types are `"checking"` and `"savings"`.

```java
import com.hamidouwb.controller.AccountController;
import com.hamidouwb.models.*;

AccountController bank = new AccountController();

Customer alice = bank.createCustomer("Alice", "12 High Street", "person");
Customer acme  = bank.createCustomer("Acme Ltd", "1 Industrial Way", "company");

Account checking = bank.createAccount(alice, "checking");
SavingsAccount savings = (SavingsAccount) bank.createAccount(alice, "savings");

checking.deposit(100);
savings.deposit(500);
savings.setInterestRate(2);
savings.addInterest();            // 500 + 2% = 510

alice.chargeAllAccounts(10);      // a person pays 10 on every account
checking.getBalance();            // 90.0
savings.getBalance();             // 500.0

bank.removeCustomer(alice);       // also removes Alice's two accounts
bank.getCustomers().size();       // 1 (only Acme is left)
bank.getAccounts().size();        // 0
```

`createAccount` returns the general `Account` type. To use savings-only methods like `addInterest`, cast the result to `SavingsAccount`, as in the example above.
