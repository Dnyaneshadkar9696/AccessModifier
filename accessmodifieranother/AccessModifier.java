package accessmodifieranother;

import accessModifier.*;

public class AccessModifier extends Vehicle{
	
	public void callprotected() {
		super.useOfprotected();
	}
	
	public static void main(String[] args) {
		
		AccessModifier ac = new AccessModifier();
		ac.bikeTwo();
		System.out.println();
		ac.myCar();
		ac.useOfprotected();
		
		
	}
	
	
	
	
	
	

}
