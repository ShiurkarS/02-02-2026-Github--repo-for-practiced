package SynchronizationWaitsinSelenium;

import java.util.Set;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Cookie4 {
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
//		
//		System.out.println("===========================After getting all cookies now we want specific cookies===========================");
//		
//		
//		
//		Cookie cookiess = driver.manage().getCookieNamed("OCSESSID");
//		
//		System.out.println(cookiess);
		
		Set<Cookie> cookies = driver.manage().getCookies();
		
		for(Cookie S1:cookies) {
			
			System.out.println(S1);
		}
		
		System.out.println("After getting all cookies now we want specific cookie ");
		
		
		
		@Nullable
		Cookie Specificcookie = driver.manage().getCookieNamed("language");
		
		
		System.out.println(Specificcookie);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
