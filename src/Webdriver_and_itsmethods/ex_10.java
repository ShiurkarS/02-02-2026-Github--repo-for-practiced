package Webdriver_and_itsmethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class ex_10{
	public static void main(String[] args) throws InterruptedException {
WebDriver driver=new ChromeDriver();
     driver.get("https://www.youtube.com/");
     Thread.sleep(2000);
   
//     driver.navigate().to("https://www.facebook.com/");
//     Thread.sleep(2000);
//     
//     driver.navigate().back();
//     
//     Thread.sleep(2000);
//     
//     driver.navigate().forward();
//     Thread.sleep(2000);
//     
//     
//     driver.navigate().refresh();
     
     
     driver.navigate().to("https://www.facebook.com/");
     
     Thread.sleep(3000);
     
     driver.navigate().back();
     Thread.sleep(2000);
     
     
     driver.navigate().forward();
     Thread.sleep(2000);
     
     driver.navigate().refresh();
     
     
     
     
     
     
     
     
	}
}