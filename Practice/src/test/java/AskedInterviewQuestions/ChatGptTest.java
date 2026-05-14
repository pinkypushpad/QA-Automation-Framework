package AskedInterviewQuestions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import jdk.internal.org.jline.utils.Log;

public class ChatGptTest {

  @Test
  public void redirectToChatGPTTest()
  {
    
    WebDriver driver = new ChromeDriver();
    
    Actions act = new Actions(driver);
    
    driver.get("https://www.flipkart.com/");
    WebElement wev = driver.findElement(By.xpath("//div[@class=\"zj_MPn k917Wb\"]//a[@class=\"tVzyDb\"][2]"));
    act.clickAndHold(wev);
    Log.info("click and hold");
    System.out.println("cliked and hold");
    driver.quit();

    
  }
}
