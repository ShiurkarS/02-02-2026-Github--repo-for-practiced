package Constructor;
public class Sample5{
//      int num1;
//      int num2;
//      
//      Sample5(int a,int b){
//    	  
//    	  num1=a;
//    	  num2=b;
//    	  
//    	  
//   }
//      public void Add() {
//    	  
//    	  System.out.println(num1+num2);
//      }
//      public void DIV() {
//    	  System.out.println(num1/num2);
//      }
//      
//      public static void main(String[] args) {
//		
//    	  Sample5 XX=new Sample5(30, 10);//user define constructor with parameter same class
//    	  XX.Add();
//    	  XX.DIV();
//    	  
//    	  Sample6 YY=new Sample6(20, 10);//user define constructor with parameter diff class
//    	  
//    	  YY.Add();
//    	  YY.sub();
//    	  
//    	  
//	}
	
	
	
	
	int num1;
	int num2;
	

	
	
	public Sample5(int a,int b) {
		
		num1=a;
		num2=b;
		
}
	public void Add() {
		
		System.out.println(num1+num2);
	}
	public void multi() {
		
		System.out.println(num2*num1);
	}
	
	public static void main(String[] args) {
		Sample5 XX=new Sample5(12, 12);
		
		XX.Add();
		XX.multi();
	}

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
