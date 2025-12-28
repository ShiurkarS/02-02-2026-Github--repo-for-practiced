package Exception_handling;

public class Sample9 {
	
	public static void main(String[] args) {
		
		String S="OMESH";
		
	
		
		
		
		
		
//		
//		try {
//		
//		
//		System.out.println(S.charAt(9));
//			
//		}
//		catch(StringIndexOutOfBoundsException M) {
//			
//			System.out.println("StringIndexOutOfBoundsException handled");
//			
//		}
//		finally {
//			
//			System.out.println("running");
//		}
//		
//		System.out.println("jshwiws");
		
		
		try {
			System.out.println(S.charAt(9));
		}
		catch(StringIndexOutOfBoundsException E) {
			
			System.out.println("StringIndexOutOfBoundsException handled");
			
		}
		finally {
			
			System.out.println("Hi from Shubham");
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
