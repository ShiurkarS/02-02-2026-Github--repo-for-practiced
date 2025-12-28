package Array;
public class Sample2{
	public static void main(String[] args) {
		
		int Ar[]=new int[4];
		Ar[0]=1;
		Ar[1]=11;
		Ar[2]=111;
		Ar[3]=1111;
		
		
		System.out.println(Ar.length);
		System.out.println(Ar[3]);
		
		System.out.println("===============================================");
		
		
		for(int i=0; i<=3; i++) {
			
			System.out.println(Ar[i]);
			
		}
		
		System.out.println("==================================================");
		
		for(int i =4-1;  i>=0; i-- ) {
			
			System.out.println(Ar[i]);
			
		}
		
		
		}

}