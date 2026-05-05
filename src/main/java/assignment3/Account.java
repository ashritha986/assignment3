package assignment3;
import java.util.Scanner;

 public class Account {
    public static void main(String[] args) {
          
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter account number:");
        String accountNumber = sc.next();
        System.out.println("Enter Account holder name:");
        String accountHolderName = sc.next();
        System.out.println("Enter Account type:");
        String accountType = sc.next();
        double balance = 5000;
        
        BankAccount account = new BankAccount(accountNumber, accountHolderName, balance, accountType);
           
        account.displayAccountInfo();
        System.out.println("Enter deposit amount:");
        double depositAmount = sc.nextDouble();
        account.deposit(depositAmount);

        System.out.println("Enter withdrawal amount:");
        double withdrawlAmount = sc.nextDouble();
        account.withdraw(withdrawlAmount);
    }
}
