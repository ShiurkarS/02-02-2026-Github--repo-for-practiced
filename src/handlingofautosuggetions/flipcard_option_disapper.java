package handlingofautosuggetions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class flipcard_option_disapper {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
//		driver.findElement(By.xpath("//input[@class='Pke_EE']")).sendKeys("redmi 13c");
		driver.findElement(By.xpath("//input[@class='lNPl8b']")).sendKeys("redmi 13c");
		
//		(//span[@class='ryASxo'])[1]
		
		
		
		
		
	}

}

//Step to freez
//source-event listner breakpoint -load


//ctl+shift+P write focus emulate current pge