//package Exception_handling;
//public class Sample8{
//	
//	public static void main(String[] args) {
//		
//		int a=10;
//		int b=0;
//		
//		String St="Shubham";
//		
//		
//		
//		try {
//			try {
//				System.out.println(a/b);
//			}
//			catch(ArithmeticException E) {
//				
//				System.out.println("ArithmeticException Handled");
//			}
//			
//			System.out.println(St.charAt(8));
//		}
//			catch(StringIndexOutOfBoundsException E) {
//				
//				System.out.println("StringIndexOutOfBoundsException handled");
//				
//			}
//		
//		System.out.println("Hi from Shubham");
//		}
//		
//}
package Exception_handling;
public class Sample8{
	public static void main(String[] args) {
		
		int a=10;
		int b=0;
		String S1="Shubham";
	
		
		
		
		
		try {
			try {
				System.out.println(a/b);
				}
			catch(ArithmeticException E) {
				
				System.out.println("Arithmatic exception handled");
				
			}
			
			System.out.println(S1.charAt(9));
			
			
		}
		catch(StringIndexOutOfBoundsException E ) {
			
			System.out.println("Stringindexoutofbound exception handled");
			
		}
		
		System.out.println("Hi from shubham");
		
		
				
	}
}
