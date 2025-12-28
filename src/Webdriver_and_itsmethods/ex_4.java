package Webdriver_and_itsmethods;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ex_4 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.youtube.com/");
		Thread.sleep(3000);

//        @Nullable
//		String title = driver.getTitle();
//        
//        System.out.println(title);
		
		
		
		System.out.println(driver.getTitle());
        
		
		
	
			
		
		
	}

}
