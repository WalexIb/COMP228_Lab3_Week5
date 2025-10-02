package com.ai.wk5.lab3;

import java.util.Scanner;

public class DriverMain_AI {

	public static void main(String[] args) {
		
		// Scanner object for user input
		Scanner scanner = new Scanner(System.in);
		
		// Dynamically create 3 BankAccount objects
		System.out.println("=== Creating 3 BankAccount objects ====");
		
		BankAccount_AI[] accounts = new BankAccount_AI[3];
		
		for (int i = 0; i < accounts.length; i++) {
			System.out.print("\nEnter account number for Account " + (i + 1) + ": ");
			String accountNumber = scanner.nextLine();
			
			System.out.print("Enter initial balance for Account " + (i + 1) + ": ");
			double initialBalance = scanner.nextDouble();
			scanner.nextLine(); // Consume newline
			
			accounts[i] = new BankAccount_AI(accountNumber, initialBalance);
			System.out.println("Acount created with balance: $" + accounts[i].getBalance());
		}
		
	// Run 1: Deposit $1000 into 1st account
		System.out.println("\n === Run 1: Deposit $1000 into 1st account ===");
		System.out.print("Enter deposit amount for Account 1: ");
		double depositAmount = scanner.nextDouble();
		accounts[0].deposit(depositAmount);
		System.out.println("New balance after deposit: $" + accounts[0].getBalance());
		
	// Run 2: Withdraw $600 from first account
		System.out.println("\n === Run 2: Withdraw $600 from first account ===");
		System.out.print("Enter withdrawal amount for Account 1: ");
		double withdrawAmount = scanner.nextDouble();
		accounts[0].withdraw(withdrawAmount);
		System.out.println("New balance after withdrawal: $" + accounts[0].getBalance());
		
		// Run 3: Withdraw $2500 from first account (testing insufficient funds exception)
		System.out.println("\n === Run 3: Withdraw $2500 from first account ===");
		System.out.print("Enter withdrawal amount for Account 1: ");
		double excessWithdrawAmount = scanner.nextDouble();
		accounts[0].withdraw(excessWithdrawAmount);
		System.out.println("Balance after attempted withdrawal: $" + accounts[0].getBalance());
		
		scanner.close();
	}

}
