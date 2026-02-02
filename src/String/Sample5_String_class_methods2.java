package String;

public class Sample5_String_class_methods2 {
	
	public static void main(String[] args) {
		
		String S1="velocity";
		String S2="abcd";
		String S3="  xyz abc  ";
		String S4="my name is abc";
		
		
		System.out.println(S1+S2);
		System.out.println(S1.concat(S2));
		
		System.out.println("=====================");
		
		System.out.println(S3.trim());
		System.out.println(S4.replace("name", "girlfriend"));
		
		System.out.println("========================");
		
		String[] ar = S4.split(" ");
		
		System.out.println(ar.length);
		System.out.println(ar[2]);
		
		System.out.println("=================");
		
		
		
		for(int i=0; i<=ar.length-1; i++) {
			
		 System.out.println(ar[i]);
			
		}
	}
	
	
	

	

}
