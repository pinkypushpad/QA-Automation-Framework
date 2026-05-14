package AskedInterviewQuestions;


import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

	public class KrishnaFoodLoginTest {

    WebDriver driver;
    @Test
    public void navigateToEthnicDresses() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        Actions actions = new Actions(driver);
        driver.get("https://www.flipkart.com/");

        // ✅ Close login popup if present
        try {
            WebElement closeBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='✕']")));
            closeBtn.click();
        } catch (Exception e)
        {
            System.out.println("Login popup not displayed");
        }
        // ✅ Hover on Fashion
        WebElement fashion = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Fashion']")));
        actions.moveToElement(fashion).perform();
        
        System.out.println("Hovered on Fashion");

        // ✅ Hover on Women Ethnic
        WebElement womenEthnic = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[normalize-space()='Women Ethnic']")));
        actions.moveToElement(womenEthnic).perform();
        System.out.println("Hovered on Women Ethnic");

        // ✅ Click on Ethnic Dresses
        WebElement ethnicDresses = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Ethnic Dresses')]")));
        ethnicDresses.click();
        System.out.println("Clicked on Ethnic Dresses");
        
        //Step 2 after clicking on Ethnic dresses u have to find the all black kurties 
        List<WebElement> listOfBlack = driver.findElements(By.xpath("//div[text()='Black']"));
        System.out.println("total number of black    :"+listOfBlack.size());
        
        for(WebElement element:listOfBlack) {
        	System.out.println(" only element    ----"+element);
        	System.out.println("Element with getText      -------- "+element.getText());
        }
        
        // ✅ Proper browser close
        driver.quit();
    }

}


		

		
		
		
		
		
		
		
//		driver.findElement(By.xpath("//p[contains(text(),'Sign')]")).click();
//
//		driver.findElement(By.xpath("//input[@id=\"email_or_phone\"]")).sendKeys("corporateci77@gmail.com");
//
//		driver.findElement(By.xpath("//input[@id=\"password\"]")).sendKeys("12345678");
//
//		driver.findElement(By.xpath("//button[@type=\"submit\" and @id=\":r1a:\"]")).click();
//
//		Thread.sleep(3000);
//		// Fetch customer name displayed on UI after login
//
//		driver.findElement(By.xpath("//button[@type='button' and @class=\"MuiButtonBase-root MuiBox-root mui-style-tnvq3\"]")).click();
//
//		driver.findElement(By.xpath("//p[contains(text(),'Profile')]")).click();
//		//As user name presents two times and location is same allmost then will use here list of webelements
//
//
//		List<WebElement> names = driver.findElements(By.xpath("//p[text()='Pinky Pushpad']"));
//
//		String UserNameAfterLogin;
//
//		for (WebElement name : names)
//		{
//			if (name.isDisplayed())
//			{
//				UserNameAfterLogin = name.getText();
//
//				System.out.println("User Name: " + name.getText());
//				break; // stop after the visible one
//			}
//		}

	