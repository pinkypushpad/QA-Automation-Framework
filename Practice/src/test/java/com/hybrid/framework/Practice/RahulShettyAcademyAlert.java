package com.hybrid.framework.Practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class RahulShettyAcademyAlert {
	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		String name = "Pinky";

		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.findElement(By.cssSelector("#name")).sendKeys(name);
		driver.findElement(By.cssSelector("#alertbtn")).click();

		String actualStr = driver.switchTo().alert().getText();
		Assert.assertEquals(actualStr.contains(name), true);

		if (actualStr.contains(name)) {
			System.out.println("the value of alert is: " + actualStr);
		}

		// driver.switchTo().alert().accept();
		driver.findElement(By.cssSelector("#confirmbtn")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		driver.switchTo().alert().dismiss();

		System.out.println("clicked on cncel button");

		driver.quit();

	}

}
