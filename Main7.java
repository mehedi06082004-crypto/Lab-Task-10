import java.util.ArrayList;

class Account {
    String name;
    int accountNumber;
    double balance;

    Account(String name, int accountNumber, double balance) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance");
        }
    }

    void display() {
        System.out.println("Account: " + accountNumber + ", Name: " + name + ", Balance: " + balance);
    }
}

class Bank {
    ArrayList<Account> accounts = new ArrayList<>();

    void addAccount(Account a) {
        accounts.add(a);
        System.out.println("Account added: " + a.accountNumber);
    }

    void removeAccount(Account a) {
        accounts.remove(a);
        System.out.println("Account removed: " + a.accountNumber);
    }
}

public class Main7 {
    public static void main(String[] args) {
        Bank bank = new Bank();
        Account a1 = new Account("Alice", 101, 1000);
        Account a2 = new Account("Bob", 102, 2000);

        bank.addAccount(a1);
        bank.addAccount(a2);

        a1.deposit(500);
        a2.withdraw(1000);

        a1.display();
        a2.display();

        bank.removeAccount(a1);
    }
}
