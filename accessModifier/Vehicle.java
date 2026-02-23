package accessModifier;


public class Vehicle {
	
	// for outer class we only use public and default
	
	// for inner class we can use any access specifier
	
	private void carInfo() {
		
		System.out.println("This is the BMW car ");
	}
	
	// we have to write the main method here as when we use the private key word.
	
	private void bikeInfo() {
		
		System.out.println("This is the Kawasaki Bike ");
	}
	// we can access this method only in the Vehicle class not in other class
	
	
	 void carTwo() {
		System.out.println("The next Car is Bugatti..");
		
	}
	
	// now for above method the access specifier is default so its accessebility is in the package
	 
	 
	 protected void bikeTwo() {
		 System.out.println("The next bike is Hero Spleander...");
	 }
	 
	 
	 protected void myCar()
	 {
		 System.out.println("Name - G wagan");
		 System.out.println("Model - s3dl");
		 System.out.println("Prise - 3434344");
		 System.out.println("Allowed to Drive.");
	 }
	
	 protected void useOfprotected() {
			System.out.println("Protechted is used here and tried to access in another class this method");
		}
	
	
	
	
	
	

}
