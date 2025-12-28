package AAA;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class paralleltesting2 {

	@Test
	public void TC1() throws InterruptedException {
		WebDriver driver=new ChromeDriver();
	    driver.get("https://www.instagram.com/");
	    Thread.sleep(3000);
	    driver.quit();
	    
			
	}
	}
