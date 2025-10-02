package com.ai.wk5.lab3;

public class BankAccount_AI {

	// Attributes
	private final String accountNumber;
	private double balance;
	
	
	// Constructor with validation
	public BankAccount_AI(String accountNumber, double initialBalance) {
		if (accountNumber == null || accountNumber.isEmpty()) {
			throw new IllegalArgumentException("Account number cannot be null or empty.");
		}
		if (initialBalance < 0) {
			throw new IllegalArgumentException("Initial balance cannot be negative.");
		}
		this.accountNumber = accountNumber;
		this.balance = initialBalance;
	}
	
	// Deposit method
	public void deposit(double amount) {
		if (amount <= 0) {
			System.out.println("Deposit amount must be positive.");
			return;
		}
		
		balance += amount;
		System.out.println("You deposited: $" + amount + ", Previous balance: $" + String.format("%.2f", (balance - amount)));
	}
	
	// Withdraw method
	public void withdraw(double amount) {
		if (amount <= 0) {
			System.out.println("Withdrawal amount must be positive.");
			return;
		}
		if (amount > balance) {
			System.out.println("Insufficient funds for withdrawal.");
			return;
		}
		
		balance -= amount;
		System.out.println("You withdrew: $" + amount + ", Previous balance: $" + String.format("%.2f", (balance + amount)));
	}
	
	// Getters
	
	public String getBalance() {
		return String.format("%.2f", balance);
	}	
	
	public String getAccountNumber() {
		return accountNumber;
	}
}
