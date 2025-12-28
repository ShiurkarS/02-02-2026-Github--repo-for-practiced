package Star_Pattern;
public class Sample12{
	public static void main(String[] args) {
		
//		int Space=2;
//		int Star=5;
//		
//		for(int i=1; i<=3; i++) {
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
//			Space++;
//			Star=Star-2;
//			
//		}
		
		
		
		
		int Space=2;
		int Star=5;
		
		
		for(int i=1; i<=3; i++) {
			
			for(int j=1; j<=Space; j++) {
				
				System.out.print(" ");
				
			}
			for(int j=1; j<=Star; j++) {
				
				System.out.print("*");
				
			}
			
			System.out.println();
			Star=Star-2;
			Space++;
			
			
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
}