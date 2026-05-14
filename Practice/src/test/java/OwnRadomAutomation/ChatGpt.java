package OwnRadomAutomation;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ChatGpt 
{
	WebDriver driver;

	@Test
	
	public void redirectToChatGPT() throws InterruptedException
	{

     driver = new ChromeDriver();
     
     driver.get("chatgpt.com");
     
     driver.findElement(By.xpath("//div[@id=\"prompt-textarea\"]")).sendKeys("hi how are u");
     driver.findElement(By.xpath("//button[@id=\"composer-submit-button\"]")).click();
     driver.close();



	}
	

}
