package Star_Pattern;
public class Sample14{
	
	public static void main(String[] args) {
		
//		*
//		**
//		***
//		****
//		*****
//		****
//		***
//		**
//		*


//		int Star=1;
//		
//		for(int i=1; i<=9; i++) {
//			
//			for(int j=1; j<=Star; j++) {
//				
//				System.out.print("*");
//				
//			}
//			
//			System.out.println();
//			if(i<5) {
//				
//				Star++;
//				
//				
//			}
//			else {
//				
//				Star--;
//				
//			}
//			
//		}
		
		
		
			
		int Star=1;
		
		
		for(int i=1; i<=9; i++) {
			
			for(int j=1; j<=Star; j++) {
				
				System.out.print("*");
				
			}
			
			System.out.println();
			if(i<5) {
				
				Star++;
				
				
			}
			else {
				
				Star--;
				
			}
			
		}
		
		
		
		
	}
}