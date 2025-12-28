package Access_Specifiers;

public class Public_Sample1 {
	
	public int num1;
	
	 public  Public_Sample1() {
		 
		 num1=13;
		 
		
	}
	 
	 public void Squareofno() {

	 System.out.println(num1*num1);
	 }
	 
	 public static void main(String[] args) {
		
		 Public_Sample1 ZZ=new Public_Sample1();
		 ZZ.Squareofno();
		 System.out.println(ZZ.num1);
	}

}
