package Casting;

public class casting4 {
	
	public static void main(String[] args) {
		
		parent4 p=new child4();
		p.Bike();
		p.car();
		
		child4 c=(child4)p;
		c.home();
		c.car();
		c.Bike();
		
	}

}
