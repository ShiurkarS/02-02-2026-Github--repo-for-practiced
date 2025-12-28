package SynchronizationWaitsinSelenium;

import java.util.Set;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Cookie3 {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://tutorialsninja.com/demo/");
	
		
//		Set<Cookie> cookies = driver.manage().getCookies();
//		
//		for(Cookie S1:cookies) {
//			
//			System.out.println(S1);
//		}
//		
//		driver.manage().deleteCookieNamed("currency");
//		
//		
//		System.out.println("====================After deleting cookie==================");
//		
//		
//		Set<Cookie> cookies2 = driver.manage().getCookies();
//		
//		for(Cookie S2:cookies2) {
//			
//			System.out.println(S2);
//			
//		}
		
		
		
		Set<Cookie> cookies = driver.manage().getCookies();
		
		
		for(Cookie S1:cookies) {
			
			System.out.println(S1);
		}
		
		
		
		driver.manage().deleteCookieNamed("currency");
		
		
		
		System.out.println("After deleting cookie");
		
		
		
		Set<Cookie> S2 = driver.manage().getCookies();
		
		
		for(Cookie S11:S2) {
			
			
			System.out.println(S11);
			
		}
		
		
		
		
		
		
		
	}

}
