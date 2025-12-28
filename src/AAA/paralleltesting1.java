package AAA;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class paralleltesting1 {

	@Test
	public void TC1() throws InterruptedException {
		WebDriver driver=new ChromeDriver();
	    driver.get("https://www.facebook.com/login.php");
	    Thread.sleep(3000);
	    driver.quit();
	    
			
	}
}
