class BankAccount {
    String accountNumber, holderName;
    double balance;

    public BankAccount(String accNum, String name, double bal) {
        accountNumber = accNum;
        holderName = name;
        balance = bal;
    }

    void deposit(double amount) { balance += amount; }
    void withdraw(double amount) { if(balance >= amount) balance -= amount; } 
    void displayBalance() { System.out.println(holderName + " Balance: " + balance); } 
}

public class BankScenario {
    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount("101", "Rammu", 5000); 
        BankAccount acc2 = new BankAccount("102", "shambhu", 3000);

        acc1.deposit(1000); 
        acc2.withdraw(500);

        acc1.displayBalance(); 
        acc2.displayBalance();
    }
}