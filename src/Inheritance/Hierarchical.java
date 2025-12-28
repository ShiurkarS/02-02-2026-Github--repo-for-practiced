package Inheritance;

public class Hierarchical {
	
	public static void main(String[] args) {
		
		Son1 XX=new Son1();
		XX.Bike();
		XX.Car();
		XX.Mob();
		XX.Home();
		XX.Phone();
		
		
		System.out.println("+++++++++++++++++++++++++=Assets of Second child+++++++++++++++++++++++++++");
		
		
		Son2 XXX=new Son2();
		XXX.Bike();
		XXX.Car();
		XXX.Home();
		XXX.Mob();
		XXX.Phone2();
		
		
		System.out.println("+++++++++++++++++++++++++++++Assets of Third Child++++++++++++++++++++++++++");
		
		Son3 XXXX=new Son3();
		
		XXXX.Bike();
		XXXX.Car();
		XXXX.Home();
		XXXX.Mob();
		XXXX.Phone();
	}

}
