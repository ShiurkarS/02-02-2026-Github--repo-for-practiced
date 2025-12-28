package Webdriver_and_itsmethods;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ex_5 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.youtube.com/");
		Thread.sleep(3000);
	   
		
		
//		@Nullable
//		String actualtitle = driver.getTitle();
//		
//		System.out.println(actualtitle);
//		
//        String expectedtitlt="YouTube";
//        
//        if(actualtitle.equals(expectedtitlt)) {
//        	
//        	
//        	System.out.println("navigate to correct title");
//        	
//        	
//         }
//        else {
//        	
//        	System.out.println("navigate to incorrect title");
//        }
//		
		
		@Nullable
		String actualtitle = driver.getTitle();
		
		System.out.println(actualtitle);
		
		String Expectedtitle = "YouTube";
		
		if(actualtitle.equals(Expectedtitle)) {
			
			System.out.println("Text get matched");
			
		}
		else {
			
			System.out.println("Text is not match");
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	
		
}
}