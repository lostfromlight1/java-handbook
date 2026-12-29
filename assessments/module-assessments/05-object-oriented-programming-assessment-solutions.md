# Solutions: Module 05 — Object-Oriented Programming

> **Assessment:** [05-object-oriented-programming-assessment.md](05-object-oriented-programming-assessment.md)  
> Attempt the assessment before reading these solutions.

Verified solution programs were compiled and run on Oracle JDK 21.0.9 (`javac 21.0.9`) on 2026-12-29.

## Part A — Conceptual Questions

1. Parallel arrays rely on a shared index. Sorting or editing one array can separate a name from its balance. An `Account` stores the owner and balance on one object, and `deposit` uses that object's state.
2. Identity asks which object a reference names. Values are the current field contents. Two objects can hold matching values and still be different objects.
3. `alias` and `first` refer to the same counter, so `first.count()` also shows the incremented value.
4. A class is a named type and blueprint. An object is one instance of that class, usually created with `new`.
5. The declaration introduces a local variable. A local must be assigned before use. An object appears when `new` runs and a reference is stored.
6. The receiver is `ada`. Inside `deposit`, `this` is that same account.
7. The call throws `NullPointerException`. Arguments are still evaluated first; the `null` target fails when the instance method is located.
8. `private` limits access to the same class. `public` publishes the member to code that can access the class.
9. The field name is hidden, and any caller can still write any balance through the setter. The object's rules never run.
10. Encapsulation hides representation and controls access. Abstraction separates what the caller needs from how the object fulfills it.
11. Abstraction is a design idea. A class with a clear public surface already abstracts. `interface` is a later Java tool for shared contracts.
12. Every subclass object should also be a superclass object, and the superclass promises should still make sense.
13. A log is not an account. Inheritance would publish account operations on a log. The log should hold an account instead.
14. Declared type is the variable or parameter type the compiler uses. Runtime type is the class of the object the reference names.
15. `second` has declared type `Account`, which allows `label()`. The object is a `SavingsAccount`, so the savings `label` body runs.
16. Has-a means one object holds another as a part or collaborator. Prefer composing when is-a is false and the need is to use another object's services.

## Part B — Coding Challenges

### B1

```java
public class CounterDemo {
    public static void main(String[] args) {
        Counter first = new Counter(1);
        Counter second = new Counter(1);
        first.increment();
        System.out.println("first=" + first.count());
        System.out.println("second=" + second.count());
        System.out.println("sameObject=" + (first == second));
    }
}

class Counter {
    private int count;

    Counter(int start) {
        this.count = start;
    }

    void increment() {
        count = count + 1;
    }

    int count() {
        return count;
    }
}
```

**Verified output:**

```text
first=2
second=1
sameObject=false
```

The two `new` expressions create two objects. Incrementing `first` leaves `second` at `1`. `==` is `false` because the variables name different objects.

### B2

```java
public class SafeAccount {
    public static void main(String[] args) {
        Account ada = new Account("Ada", 100);
        System.out.println("deposit25=" + ada.deposit(25));
        System.out.println("deposit0=" + ada.deposit(0));
        System.out.println("balance=" + ada.balance());
    }
}

class Account {
    private final String owner;
    private int cents;

    public Account(String owner, int cents) {
        this.owner = owner;
        this.cents = cents;
    }

    public int balance() {
        return cents;
    }

    public boolean deposit(int amount) {
        if (amount <= 0) {
            return false;
        }
        cents = cents + amount;
        return true;
    }
}
```

**Verified output:**

```text
deposit25=true
deposit0=false
balance=125
```

The positive deposit changes the hidden balance. The zero deposit is refused, so the balance stays `125`.

### B3

```java
public class LabelPrint {
    public static void main(String[] args) {
        Account checking = new Account("Ada", 125);
        Account savings = new SavingsAccount("Lin", 275, 10);
        printLabel(checking);
        printLabel(savings);
    }

    static void printLabel(Account account) {
        System.out.println(account.label());
    }
}

class Account {
    private final String owner;
    private int cents;

    public Account(String owner, int cents) {
        this.owner = owner;
        this.cents = cents;
    }

    public String label() {
        return owner + ":" + cents;
    }
}

class SavingsAccount extends Account {
    private final int ratePercent;

    public SavingsAccount(String owner, int cents, int ratePercent) {
        super(owner, cents);
        this.ratePercent = ratePercent;
    }

    public String label() {
        return super.label() + ":savings:" + ratePercent;
    }
}
```

**Verified output:**

```text
Ada:125
Lin:275:savings:10
```

`printLabel` has one call, `account.label()`. The checking object uses `Account.label`. The savings object uses `SavingsAccount.label`.

## Part C — Debugging Exercises

### C1

`deposit` needs a receiver. `Account` is the class, not an account object. Legal fix: `ada.deposit(25);` after `ada` refers to an `Account`.

### C2

`ada` is a local variable with no default value. `javac` rejects `ada.deposit(25)` because `ada` might not have been initialized.

### C3

`javac` reports that `cents` has private access in `Account`.

### C4

The subclass constructor does not call `super(owner, cents)`. The compiler inserts `super()`, and `Account` has no no-argument constructor.

### C5

The compiler uses the declared type `Account`. `Account` does not declare `ratePercent()`, so the call is illegal even though the runtime object is a savings account.

### C6

Both holders refer to one account object. The deposit changes that object's balance, so the printer's later `label()` reads the new value.

## Part D — Advanced / Expert Problems

1. `first == second` is `false` because `new` created two objects. A hand comparison of owners and balances finds matching values. Identity and values are different questions.
2. Both types publish the same what: `balance()` returns `125`. They use different hows: a running field versus a sum of stored deposits.
3. The runtime type chooses the body. The declared type `Account` only decides that `label()` is a legal call.
4. A printer has an account, or uses an account. It is not an account. Build `StatementPrinter` with an `Account` field and call `account.label()`.

## Extra composition check

The following program was also compiled and run, as a worked has-a example:

```java
public class CustomerHold {
    public static void main(String[] args) {
        Account account = new Account(100);
        Customer ada = new Customer("Ada", account);
        ada.deposit(25);
        System.out.println("name=" + ada.name());
        System.out.println("balance=" + ada.balance());
    }
}

class Account {
    private int cents;

    public Account(int cents) {
        this.cents = cents;
    }

    public boolean deposit(int amount) {
        if (amount <= 0) {
            return false;
        }
        cents = cents + amount;
        return true;
    }

    public int balance() {
        return cents;
    }
}

class Customer {
    private final String name;
    private final Account account;

    public Customer(String name, Account account) {
        this.name = name;
        this.account = account;
    }

    public String name() {
        return name;
    }

    public boolean deposit(int amount) {
        return account.deposit(amount);
    }

    public int balance() {
        return account.balance();
    }
}
```

**Verified output:**

```text
name=Ada
balance=125
```
