
package AAA;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Parallel_testing {
	@Test
	public void Facebook() throws InterruptedException{
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/login.php");
		Thread.sleep(5000);
		driver.quit();
		
		
	}
	}

