package Framework2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class pom_with_pagefactory4 {
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		Thread.sleep(4000);
		
		
		pom_with_pagefactory1 login=new pom_with_pagefactory1(driver);
		
		login.username();
		login.password();
		login.click();
		
		Thread.sleep(3000);
		
		pom_with_pagefactory2 main=new pom_with_pagefactory2(driver);
		main.logo();
		main.menu();
		Thread.sleep(3000);
		
		pom_with_pagefactory3 logout=new pom_with_pagefactory3(driver);
		logout.logout();
		
		driver.close();
		
		
		
	}

}
