package Constructor;

public class practice {
	
	
	int num1;
	int num2;
	String name;
	
	
	
	
	practice(int a,int b){
		
		num1=a;
		num2=b;
		
		
		
	}
	
	practice(String fullname){
		
	  name=fullname;
	  
		
	}
	
	public void add() {
		
		System.out.println(num1+num2);
		
	}
	
	public void mul() {
		
		System.out.println(num1*num2);
	}
	
	public void fullnamem() {
		
		System.out.println(name);
	}
	
	
	
	
	public static void main(String[] args) {
		
		practice p=new practice(12, 13);
		p.add();
		p.mul();
		
		practice pp=new practice("Shubham");
		
		pp.fullnamem();
		
		
		
		
		
		
		
		
		
		
		
		
		
				
		
		
	}
	

}
