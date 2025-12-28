

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ex_6getalldatafromtable {
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("F:\\HTML for Webtable\\sample2.html");//sample2
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
//		for(int i=1; i<=4; i++) {
//
//			for(int j=1; j<=3; j++) {
//				
//				if(i==1) {
//					
//					String text = driver.findElement(By.xpath("//table[@border=\"1\"]//tr["+i+"]/th["+j+"]")).getText();
//					System.out.print(text+" ");
//					
//					
//					
//				}
//				else {
//					
//					String text = driver.findElement(By.xpath("//table[@border=\"1\"]//tr["+i+"]/td["+j+"]")).getText();
//					System.out.print(text+" ");
//					
//				}
//				
//			}
//			System.out.println();
//		}
		
		
		
		
	for(int i=1; i<=4; i++) {
		
		for(int j=1; j<=3; j++) {
			
			if(i==1) {
				String text = driver.findElement(By.xpath("//table[@border='1']//tr["+i+"]/th["+j+"]")).getText();
				System.out.println(text+" ");
			}
			else {
				
				String text = driver.findElement(By.xpath("//table[@border='1']//tr["+i+"]/td["+j+"]")).getText();
				System.out.println(text+" ");
			}
			
	
			
			
		}
		System.out.println();
		
	}
		
	}
	}
		
			

	
		
	


