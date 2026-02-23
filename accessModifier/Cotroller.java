package accessModifier;

import accessmodifieranother.BankOperations;

public class Cotroller  {
	
	public static void main(String[] args) {
		
		
		// public -> anyone can access the file
		// private -> The data is accessed only with the class
		// default -> The data is accessed only within the package
		// protected -> The data can be accessed in another class of another package but the inheritance is compulsory else it will not work
		
		Vehicle v = new Vehicle();
		v.carTwo();
		
		Cotroller c = new Cotroller();
		c.print();
		
		// syso Bank Operation
		
		
		
		
		BankAccount a;
		a = new BankOperations();
		a.deposit(500);
		a.withdraw(200);  // i accessed thouth reference creation 
		System.out.println();
		BankOperations bk = new BankOperations();
		bk.display();
		
		
		
		// 
		
		
//		v.carInfo();
		// i cannot call the method as its access specifier is private.
		
		
	}
	
	private void print() {
		this.info();
		// we called using this keyword.
	}
	
	private void info() {
	
		System.out.println("We use private here and called it in the same class");
	}

}
