package Casting;

public class case3 {


	public static void main(String[] args) {
		
		int i=10;
		float j=i;
		
		j=100.10f;
		
		
		System.out.println(j);
		
		
		
		double d=100.3d;
		int ll=(int)d;
		
		
		ll=10;
		
		System.out.println(ll);
		
		case2 XX=new case1();
		XX.M2();
		
		
		
		case1 X=(case1)XX;
		
		X.M1();
		X.M2();
		
		
		
		
		
		
		
	}
}
