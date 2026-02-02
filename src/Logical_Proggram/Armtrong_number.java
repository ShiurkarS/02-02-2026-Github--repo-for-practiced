package Logical_Proggram;

public class Armtrong_number {
	
//	public static void main(String[] args) {
//		
//		int ormno=370;
//		
//		int add=0;
//		
//		
//		for(int i=ormno; i>0; i=i/10) {
//			
//			int rem = i%10;
//			
//			add=add+(rem*rem*rem);
//			
//			
//		}
//		
//		if(add==ormno) {
//			
//			System.err.println("Given no is armstrong no");
//		}
//		else {
//			
//			System.out.println("Given no is not armstrong no");
//		}
//		
//	
	
	

public static void main(String[] args) {
	
	int armno=153;
	
	int add=0; 
	
	for(int i=armno; i>0; i=i/10) {
		
		int rem = i%10;
		
		add=add+(rem*rem*rem);
		
		
	}
	
	if(add==armno) {
		
		
	
		System.out.println("given no is armstrong no");
		
	}
	else {
		
		System.out.println("given no is not armstrong no");
	}
}
	
		
	
	
}
		
		
	
	
