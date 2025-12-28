package screenshots;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Screenshots{
	public static void main(String[] args) throws IOException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://chatgpt.com/");
//		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
//		File dest=new File("C:\\Users\\shubham shiurkar\\eclipse-workspace\\Project11\\Screenshot4\\testcaseid 007");
//		FileHandler.copy(src, dest);
		
//		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
//		File dest=new File("C:\\Users\\shubham shiurkar\\eclipse-workspace\\Project11\\Screenshot4\\test case id 7777777777777");
//		
//		FileHandler.copy(src, dest);
		
		
		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		File dest=new File("C:\\Users\\shubham shiurkar\\Pictures\\Screenshots\\text case ID-12345678987654321");
		FileHandler.copy(src, dest);
		
		
		
		
	
		 
		
		
		
		
		
		
		
		
	
		
		
		
		
		
		
		
		
		
		
		
		
	}
}