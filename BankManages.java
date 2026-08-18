
import java.util.Scanner;

class BankManages {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String bankName = sc.nextLine();
        int userId = sc.nextInt();
        sc.nextLine();
        String userName = sc.nextLine();
        long accountNumber = sc.nextLong();
        sc.nextLine();
        String accountType = sc.nextLine();
        double balance = sc.nextDouble();

        Bank bank = new Bank(bankName, userId, userName, accountNumber, accountType, balance);
        bank.displayBankDetails();
        bank.displayUserDetails();
        bank.displayAccountDetails();
        String res = bank.createAccountSummary();
        System.out.println(res);
        double minimumBalance = sc.nextDouble();
        boolean hasMinimumBalance = bank.hasMinimumBalance(minimumBalance);
        System.out.println(hasMinimumBalance);
        sc.close();

    }
}

class Bank {

    String bankName;
    int userId;
    String userName;
    long accountNumber;
    String accountType;
    double balance;

    Bank(String bankName, int userId, String userName, long accountNumber, String accountType, double balance) {
        this.bankName = bankName;
        this.userId = userId;
        this.userName = userName;
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = balance;
    }

    void displayBankDetails() {
        System.out.println("Bank Name: " + bankName);
    }

    void displayUserDetails() {
        System.out.println("User ID: " + userId);
        System.out.println("User Name: " + userName);
    }

    void displayAccountDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Type: " + accountType);
        System.out.println("Balance: " + balance);
    }

    String createAccountSummary() {
        String accountSummary = "Bank Name: " + bankName + "\n" + "User Name: " + userName + "\n" + "Account Number: " + accountNumber + "\n" + "Account Type: " + accountType + "\n" + "Balance: " + balance;
        return accountSummary;
    }

    boolean hasMinimumBalance(double minimumBalance) {
        return balance >= minimumBalance;
    }

}
