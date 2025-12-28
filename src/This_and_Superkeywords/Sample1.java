package This_and_Superkeywords;

import bsh.This;
import net.bytebuddy.implementation.bind.annotation.Super;

public class Sample1 extends Sample2 {

//	int a=20;//this keyword is user to access the global variable from same class
//
//	
//	public void M1() {
//		
//		System.out.println(a);
//		System.out.println(this.a);
//		System.out.println(super.a);//Super keyword is user to access the global variable from difff class class
//	}
//	
//	
//	public static void main(String[] args) {
//		
//		Sample1 XX=new Sample1();
//		XX.M1();
//	}
	
	int a=100000;
	
	
	public void M1() {
		
		System.out.println(this.a);
		System.out.println(a);
		System.out.println(super.a);
		
	}
	
	public static void main(String[] args) {
		
		Sample1 XX=new Sample1();
		XX.M1();
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
