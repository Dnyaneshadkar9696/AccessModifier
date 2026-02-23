package accessmodifieranother;

import accessModifier.BankAccount;

import java.util.Scanner;

// we have to import the class when ever we use different package

public class BankOperations extends BankAccount {
	
	Scanner ss = new Scanner(System.in);
	
	@Override
	public int deposit(int a) {
		System.out.println("Enter the amount to deposit: ");
		a = ss.nextInt();
		if (a <= 0) {
			System.out.println("Invalid deposit amount.");
			return (int) super.getBalance();
		}
		// BankAccount.setBalance adds the passed value to the current balance
		super.setBalance(a);
		System.out.println("Amount " + a + " deposited successfully");
		return (int) super.getBalance();
		
	}
	
	@Override
	public int withdraw(int b) {
		System.out.println("Enter the amount to withdraw : ");
		b = ss.nextInt();
		if (b <= 0) {
			System.out.println("Invalid withdraw amount.");
			return (int) super.getBalance();
		}
		if (b > super.getBalance()) {
			System.out.println("Insufficient funds. Current balance: " + super.getBalance());
			return (int) super.getBalance();
		}
		// pass a negative value to subtract from balance because setBalance adds
		super.setBalance(-b);
		System.out.println("The Amount " + b + " is withdrawn successfully");
		return (int) super.getBalance();
	}
	
	public void display() {
		 System.out.println("Account Information : ");
		 System.out.println("Balance : "+ super.getBalance());
		 
	 }
	
}