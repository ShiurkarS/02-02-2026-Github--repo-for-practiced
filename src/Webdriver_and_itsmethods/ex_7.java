package Webdriver_and_itsmethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Options;
import org.openqa.selenium.WebDriver.Window;
import org.openqa.selenium.chrome.ChromeDriver;

public class ex_7 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.youtube.com/");
//		driver.manage().window().maximize();
		
		Options S1 = driver.manage();
		Window S2 = S1.window();
		S2.maximize();
		
		
		
		
		
		
	}

}
