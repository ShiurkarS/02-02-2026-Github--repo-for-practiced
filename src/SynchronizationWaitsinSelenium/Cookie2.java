package SynchronizationWaitsinSelenium;

import java.util.Set;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Cookie2 {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://tutorialsninja.com/demo/");
//		Set<Cookie> cookies = driver.manage().getCookies();
//		
//		System.out.println(cookies.size());
//		
//		
//		
//		for(Cookie S1:cookies)
//		{
//			System.out.println(S1);
//		}
//		
//		driver.quit();
	
	
	
	      Set<Cookie> cookies = driver.manage().getCookies();
	      
//	      System.out.println(cookies.size());
	      
	      for(Cookie S1:cookies) {
	    	  
	    	  System.out.println(S1);
	    	  
	      }
	      
	      
	      
	
	
	}
	


}
