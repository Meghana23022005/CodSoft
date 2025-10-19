import java.util.Scanner;

class BankAccount {
    private double balance;
    
    public BankAccount(double initBalance) {
        this.balance = initBalance;
    }
    
    public void deposit(double amount) {
        if(amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }
    
    public void withdraw(double amount) {
        if(amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Invalid or insufficient funds for withdrawal!");
        }
    }
    
    public void checkBalance() {
        System.out.println("Balance: " + balance);
    }
}

class ATM {
    BankAccount account;
    
    public ATM(BankAccount account) {
        this.account = account;
    }
    
    public void start() {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\nATM MENU:");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");
            choice = sc.nextInt();
            switch(choice) {
                case 1:
                    System.out.print("Enter deposit amount: ");
                    double dep = sc.nextDouble();
                    account.deposit(dep);
                    break;
                case 2:
                    System.out.print("Enter withdrawal amount: ");
                    double wd = sc.nextDouble();
                    account.withdraw(wd);
                    break;
                case 3:
                    account.checkBalance();
                    break;
                case 4:
                    System.out.println("Thank you for using the ATM!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while(choice != 4);
        sc.close();
    }
}

public class ATMInterface {
    public static void main(String[] args) {
        // You can set initial balance as needed
        BankAccount userAcc = new BankAccount(1000);
        ATM atm = new ATM(userAcc);
        atm.start();
    }
}
