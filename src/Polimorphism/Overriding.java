package Polimorphism;

public class Overriding {
	
	public static void main(String[] args) {
		
		Son XX= new Son();
		XX.Bike();
		XX.Car();
		XX.phone();
		
		System.out.println("===============After overriding methods=========================");
		
		
		
		Father X=new Father();
		X.Bike();
		X.Car();
		X.phone();
	}

	
}
