package Constructor;
public class Sample7{
	
//	int num1;
//	int num2;
//	String name;
//	
//	Sample7(){
//		
//		num1=10;
//		num2=20;
//		
//	}
//	Sample7(int a ,int b){
//		
//		num1=a;
//		num2=b;
//		
//		
//	}
//	Sample7(String a){
//		name=a;
//		
//		
//	}
//	
//	public void add() {
//		
//		System.out.println(num1+num2);
//	}
//	public void Sub() {
//		
//		System.out.println(num2-num1);
//	}
//	public void Username() {
//		
//		System.out.println(name);
//	}
//	
//	public static void main(String[] args) {
//		
//		Sample7 xx=new Sample7();
//		xx.add();
//		
//		Sample7 xxx=new Sample7(20, 10);
//		xxx.Sub();
//		
//		Sample7 xxc=new Sample7("SHUBHAM");
//		xxc.Username();
//		
//	}
	
	
	
	
	
      int num1;
      int num2;
      
      
      public Sample7(int a,int b) {
		
    	  a=num1;
    	  b=num2;
    	  
	}
      
      public void add() {
    	  
    	  System.out.println(num1+num2);
    	  
      }
      public void mul() {
    	  
    	  System.out.println(num1*num2);
      }
      


      public static void main(String[] args) {
		
    	  Sample7 XX=new Sample7(12, 13);
    	  XX.add();
    	  XX.mul();
    	  
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}