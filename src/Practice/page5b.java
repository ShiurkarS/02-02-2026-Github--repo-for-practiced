package Practice;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class page5b {
	WebDriver driver;
	public void initializebrowser() throws InterruptedException, IOException {
		
		 driver=new ChromeDriver();
			driver.get(page6u.getTD("URL"));;
			Thread.sleep(2000);
		
	}

}
