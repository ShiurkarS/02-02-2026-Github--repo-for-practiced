package Array;

import java.util.Arrays;

public class Sample4 {
	
	public static void main(String[] args) {
		
		int Ar[]=new int[5];
		
		Ar[0]=40;
		Ar[1]=20;
		Ar[2]=60;
		Ar[3]=30;
		Ar[4]=50;
		
		
		for(int i=0; i<=4; i++) {
			
			System.out.println(Ar[i]);
		}
		
		Arrays.sort(Ar);//Array sort hote ye chane for ex:32154 After Sorting it is 12345
		
		
		System.out.println("===========================");
		
		for(int i=0; i<=3; i++) {
			
			System.out.println(Ar[i]);
			
		}
		
		System.out.println("=============================");
		
		
		for(int i=3; i>=0; i--) {
			
			System.out.println(Ar[i]);
			
		}
	}

}
