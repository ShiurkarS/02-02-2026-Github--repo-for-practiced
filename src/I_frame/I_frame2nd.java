package I_frame;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class I_frame2nd{
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.w3schools.com/js/tryit.asp?filename=tryjs_myfirst");
		driver.manage().window().maximize();
//		driver.switchTo().frame("iframeResult");
//		driver.switchTo().frame("iframeResult");
		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@id='iframeResult']")));
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//button[@type='button']")).click();
		
		driver.switchTo().parentFrame();
		
		driver.findElement(By.xpath("//a[@id='menuButton']")).click();
		
		
		
		
	}
}