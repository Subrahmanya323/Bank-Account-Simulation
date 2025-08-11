import java.util.*;

class Account {
    private String accountNumber;
    private String accountHolder;
    private double balance;
    private List<String> transactionHistory;

    public Account(String accountNumber, String accountHolder, double initialbalance) { 
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = initialbalance;
        this.transactionHistory = new ArrayList<>();
        transactionHistory.add("Account created with initial balance: " + initialbalance);
    }

    public void deposit(double amount) {
        if(amount > 0){
            balance += amount;
            transactionHistory.add("Deposited: " + amount);
            System.out.println("Deposited sucessfully. ");
        }
        else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    public void withdraw(double amount) {
        if(amount >0 ) {
            if(amount <= balance) {
                balance -= amount;
                transactionHistory.add("Withdrew: " + amount);
                System.out.println("Withdrawn successfully.");
            }
            else {
                System.out.println("Insufficient balance");
            }
        }
        else {
            System.out.println("Withdrawal amount must be positive.");
        }
    }

    public void checkBalance(){
        System.out.println("Current balance: " + balance);
    }

    public void printTransactionHistory() {
        if(transactionHistory.isEmpty()) {
            System.out.println("No transactions found.");
        } else {
            System.out.println("\n---Transaction History---");
            for(String transaction : transactionHistory) {
                System.out.println(transaction);
            }
        }
    }
}

public class BankAccountSimulation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();
        System.out.print("Enter account holder name: ");
        String accountHolder = scanner.nextLine();
        System.out.print("Enter initial balance: ");
        double initialBalance = scanner.nextDouble();

        Account account = new Account(accountNumber, accountHolder, initialBalance);

        while (true) {
            System.out.println("\n--- Bank Account Menu ---");
            System.out.println("\n1. Deposit\n2. Withdraw\n3. Check Balance\n4. View Transaction \n5. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter amount to deposit: ");
                    double depositAmount = scanner.nextDouble();
                    account.deposit(depositAmount);
                    break;
                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    double withdrawAmount = scanner.nextDouble();
                    account.withdraw(withdrawAmount);
                    break;
                case 3:
                    account.checkBalance();
                    break;
                case 4:
                    account.printTransactionHistory();
                    break;
                case 5:
                    System.out.println("Exiting...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}