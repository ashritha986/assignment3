package assignment3;

import java.util.Scanner;

public class BankAccount {
	private String accountNumber;
	private String accountHolderName;
	private double balance;
	private String accountType;
	public BankAccount(String accountNumber, String accountHolderName, double balance, String accountType) {
		super();
		this.accountNumber = accountNumber;
		this.accountHolderName = accountHolderName;
		this.balance = balance;
		this.accountType = accountType;
	}
	public String getAccountNumber() {
	
		return accountNumber;
	}
	
	public String getAccountHolderName() {
		return accountHolderName;
	}
	public void setAccountHolderName(String accountHolderName) {
		if(accountHolderName!=null) {
		this.accountHolderName = accountHolderName;
		}
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	public String getAccountType() {
		if(accountType.equals("Savings") || accountType.equals("Current")) {
		
		}
		return accountType;
	}
	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}
	
	public boolean deposit(double amount) {
	
		boolean transaction = false;
		if(amount>0 && amount<50000) {
			balance = balance + amount;
			transaction = true;
			System.out.println("Depositing ₹"+amount+ "...\n Deposit successful! New Balance: ₹"+balance);
		}
		else {
			transaction = false;
			System.out.println("Attempting to deposit ₹"+amount+" Deposit failed! Maximum deposit per transaction is ₹50,000.");
		}
		return transaction;
	}
	public boolean withdraw (double amount) {
      boolean withdrawl = false;
      if(amount>0 && balance>amount) {
    	  if(balance - amount >1000) {
    		  balance = balance - amount;
    		  withdrawl = true;
    		  System.out.println("Withdrawing ₹"+amount+ "...\n Withdrawal successful! New Balance: ₹"+balance);
    	  }
      }
      else {
    	  withdrawl = false;
    	  System.out.println(" Attempting to withdraw ₹"+amount+ "...Insufficient balance! Minimum ₹1000 must be maintained.");
      }
         return withdrawl;
			}
	public void displayAccountInfo() {
		System.out.println("Creating Account...");
		System.out.println(" Account Number: "+accountNumber);
		System.out.println("Account Holder Name: "+accountHolderName);
		System.out.println("Initial Balance: "+balance);
		System.out.println("Account Type: "+accountType);
	}
	}
