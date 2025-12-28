package String;

public class Sample3 {
	public static void main(String[] args) {
		
		String M1="Shubham"; //String without new keywords
		String M2="Shubham";
		String M3="Shubham1";
		
		
		//Ex1
		if(M1==M2) {
			
			System.out.println("Both are same");
		}
		else {
			
			System.out.println("Both are not same");
		}
		
		
		//Ex2
		if(M1==M3) {
			
			System.out.println("both are same ");
			
		}
		else {
			
			System.out.println("both are not same");
		}
		
		
		
		//Ex3
		String S1=new String("Shubham");
		String S2=new String("Shubham");
		
		
		
		
		if(S1==S2) {
			
			System.out.println("Both are same");
			
		}
		else {
			
			System.out.println("Both are not same");
		}
		
		//ex4
		
		if(S1==M1) {
			
			System.out.println("Both are same");
			
		}
		else {
			
			System.out.println("Both are not same");
		}
		
		
	}

}
