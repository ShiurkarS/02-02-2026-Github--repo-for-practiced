package ControlStatement;

public class Sample3_else_if {
	
	
//	public static void main(String[] args) {
//		
//		int marks=101;
//		
//		if(marks>=120) {
//			
//			System.out.println("pass by firstclass");
//			
//			
//	}
//		else if(marks>=40& marks<=60 ) {
//			
//			System.out.println("Pass by c grade");
//			
//		}
//		else if(marks>=60&marks<=80) {
//			
//			System.out.println("pass by b grade");
//			
//		}
//		else if(marks>=80&marks<=110) {
//			
//			System.out.println("pass by a grade");
//			
//		}
//		
//		
//	}
	
	
	
	public static void main(String[] args) {
		
		int marks=50;
		
		
		if(marks>=100) {
			
			System.out.println("passed in exam");
			
		}
		else if(marks>=40 & marks<=60) {
			
			System.out.println("Passed my 3rd class");
			
		}
		else if(marks>=60 & marks<=80) {
			
			System.out.println("Passed by 2nd class");
			
		}
		else if(marks>=80 & marks<=100) {
			
			System.out.println("passed by 1st class");
			
		}
		else {
			
			System.out.println("failed in exam");
		}
		
	}
	
}
