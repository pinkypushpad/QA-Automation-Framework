package AskedInterviewQuestions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class HandleMultipleTabsWindow {
	
	
	WebDriver driver;
	@Test
	public void Handle2Windows()
	{
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://google.com");
		
		String ParentWindId = driver.getWindowHandle();
		
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://flipkart.com");

		// switch back
        driver.switchTo().window(ParentWindId);
        System.out.println("I am on Parent Window");
        
        driver.switchTo().newWindow(WindowType.WINDOW);
        
        
        
        
        
	}
	

}
