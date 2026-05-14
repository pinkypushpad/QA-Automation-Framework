package AskedInterviewQuestions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class OpenaNewTab
{
	@Test
	
	//In Java, only variables or methods are allowed inside a class, not executable statements.
	
	
	public void openBrowser() 
	
	{
	WebDriver driver = new ChromeDriver();	
	driver.get("https://google.com");
	
	
	driver.switchTo().newWindow(WindowType.TAB);
	driver.get("https://www.flipkart.com/");
	

	driver.switchTo().newWindow(WindowType.WINDOW);
	driver.get("https://krishnafood.net/");
	
	driver.quit();

	}
		
	
	
	

}
