package AAAA;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class class6B {
	
	WebDriver driver;
	
	public void initializebrowser() throws InterruptedException, IOException {
		
		 driver=new ChromeDriver();
			driver.get(class6U.getTDPF("URL"));
			driver.manage().window().maximize();
			Thread.sleep(3000);
	}

}
