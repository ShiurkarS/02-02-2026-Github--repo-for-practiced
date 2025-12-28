package Star_Pattern;
public class Sample15{
	
	public static void main(String[] args) {
		
//	     *
//	    ***
//	   *****
//	  *******
//	 *********
//	  *******
//	   *****
//	    ***
//	     *
		
//		int Star=1;
//		int Space=4;
//		
//		for(int i=1; i<=9; i++) {
//			
//			for(int j=1; j<=Space; j++) {
//				
//				System.out.print(" ");
//				
//			}
//			for(int j=1; j<=Star; j++) {
//				
//				System.out.print("*");
//				
//			}
//			
//			System.out.println();
//			
//			if(i<5) {
//				
//				Star=Star+2;
//				Space--;
//				
//				
//			}
//			else {
//				
//				Star=Star-2;
//				Space++;
//				
//			}
//			
//		}
		
		
		
		
		int Star=1;
		int Space=4;
		
		
	for(int i=1; i<=9; i++) {
		
		for(int j=1; j<=Space; j++) {
			
			System.out.print(" ");
			
		}
		for(int j=1; j<=Star; j++) {
			
			System.out.print("*");
			
		}
		System.out.println();
		
		if(i<5) {
			
			Star=Star+2;
			Space--;
			
			
			
			
		}
		else {
			
			Star=Star-2;
			Space++;
			
			
			
		}
		
	}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	
		
	}
}