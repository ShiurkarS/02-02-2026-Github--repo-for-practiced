package Access_Specifiers;

public class privateSample1 {
	
	private  int a;
	
	
	private privateSample1() {
		
		a=100;
		
	}
	
	private  void Squareofno() {
		
		System.out.println(a*a);
	}
	
	
	
	
	public static void main(String[] args) {
		privateSample1 XX=new privateSample1();
		 XX.Squareofno();
		 System.out.println(XX.a);
				
	}

}
