package com.hybrid.framework.Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RahulShettyAcademiActionsClassDemo {
	
	
	public static void main(String [] args)
	{
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		
		Actions act = new Actions(driver);
		WebElement web = driver.findElement(By.id("twotabsearchtextbox"));
		
		System.out.print("Web "+web);
		act.moveToElement(web).click().keyDown(Keys.SHIFT).sendKeys("hello").build().perform();
		
		
		
	}

}
