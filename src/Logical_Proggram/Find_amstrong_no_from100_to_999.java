package Logical_Proggram;

public class Find_amstrong_no_from100_to_999 {
	
//	public static void main(String[] args) {
//		
//		for(int i=100; i<=999; i++) {
//			
//			findarmStringNum(i);
//			
//		}
//	}
//
//	private static void findarmStringNum(int orgnum) {
//		
//		int add=0;
//		
//		for(int i=orgnum; i>0; i=i/10) {
//			
//			int rem = i%10;
//			
//			add=add+(rem*rem*rem);
//			
//			
//			
//			
//			
//		}
//		
//		if(add==orgnum) {
//			
//			System.out.println("Given no  "+orgnum+"  is armstrongno");
//			
//		}
//	
//		
//	}
	
  
	
	public static void main(String[] args) {
		
		for(int i=100; i<=999; i++) {
			
			findarmstrong(i);
			
		}
	}

	private static void findarmstrong(int orgno) {
		
		int add=0;
		
		for(int i=orgno; i>=0; i=i/10) {
			
			int rem = i%10;
			
			add=add+(rem*rem*rem);
			
		
		}
		
		if(add==orgno) {
			
			System.out.println("Given no is"+orgno+"armstrong no");
			
		}
		
		
	}
	
	
	

	




	
		
	
	}
	
	
	
	
		
		

	
	
	
	

