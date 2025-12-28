package Exception_handling;

public class Sample7 {

	public static void main(String[] args) {
		
//		String S="name";
//		
//	
//		
//		try {
//			
//			System.out.println(S.charAt(5));
//		}
//		catch(ArrayStoreException e) {
//			
//			System.out.println("ArrayStoreException handled");
//			
//			
//			
//		}
//		catch(ArrayIndexOutOfBoundsException B) {
//			
//			System.out.println("ArrayStoreException handled");
//			
//		}
//		
//		catch(MatchException Z) {
//			
//			System.out.println("MatchException handled");
//			
//		}
//		catch(Exception X) {
//			
//			X.getStackTrace();
//			
//			System.out.println("Generic exception handled");
//			
//		
//			
//			
//			
//		}
//		
//		System.out.println("hi from shubham");
		
		
		
		
		
		
		String S="Ganesh";
		
		
		
		
		
		try {
			System.out.println(S.charAt(7));	
		}
		catch(StringIndexOutOfBoundsException E) {
			
			System.out.println("Stringindexoutofboxexception Handled");
			
		}
		catch(ArrayIndexOutOfBoundsException E) {
			
			System.out.println("ArrayIndexOutOfBoundsException hanlded");
		}
		catch(ArithmeticException E) {
			
			System.out.println("ArithmeticException hanlded");
			
		}
		catch(Exception E) {
			
			System.out.println("Genetic exception handled");
		
			
		}
		
		System.out.println("Hi from shubham");
		
		
	}
}
