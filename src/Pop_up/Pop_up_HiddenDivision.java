package Pop_up;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import graphql.org.antlr.v4.runtime.tree.xpath.XPath;

public class Pop_up_HiddenDivision{
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.mobikwik.com/");
		driver.manage().window().maximize();
		
		Thread.sleep(2000);
		
//		driver.findElement(By.xpath("//span[text()='Signup'][1]")).click();
//		
//		driver.findElement(By.xpath("//input[@type='tel']")).sendKeys("12343234334");
		

	
		
//		driver.findElement(By.xpath("//span[@class='csrPtr spleft20 m_spleft7 noblur ft16 fw500 cmnHoverClsText smft13 revmpColor']")).click();
//		driver.findElement(By.xpath("//input[@type='tel']")).sendKeys("1234567");
		
		driver.findElement(By.xpath("//span[@class='csrPtr spleft20 m_spleft7 noblur ft16 fw500 cmnHoverClsText smft13 revmpColor']")).click();
		
		driver.findElement(By.xpath("//input[contains(@name,'cellNo')]")).sendKeys("123456");
		
		
		
		
	
		
		
		
		
		
		
		
		
		
		
		
		
	}
}