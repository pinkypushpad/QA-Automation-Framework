package AskedInterviewQuestions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

//🛒 Flipkart Dropdown – 3 Ways
public class HandleDropdown 
{
	WebDriver driver = new ChromeDriver();

	@Test
//✅ 1️⃣ Using findElements + for-each loop (MOST USED ✅) so here we are targetting to the Ethnic Dresses'
	public void usingFindElementsForEachloopMostUsed()
	{
		driver.get("https://www.flipkart.com/");
		driver.manage().window().fullscreen();
		// Close login popup
		driver.findElement(By.xpath("//button[text()='✕']")).click();
		
		Actions action = new Actions(driver);
		WebElement fashion = driver.findElement(By.xpath("//span[text()='Fashion']"));
		action.moveToElement(fashion).perform();
		System.out.println("My first GitHub push from Eclipse");

				System.out.println("Editing for pull request");

		driver.quit();
		
		
     }
	
	

}
