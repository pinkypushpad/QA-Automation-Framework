package com.hybrid.framework.Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_4 {
	
	
	public static void main(String str[])
	{
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		WebElement web= driver.findElement(By.id("product"));
		
		int totalNumberOfRows=web.findElements(By.tagName("tr")).size();
		
		int totalNumberOfColumns=web.findElements(By.tagName("th")).size();
		
		System.out.println("totalNumberOfRows: "+totalNumberOfRows);
		
		System.out.println("totalNumberOfColumns: "+totalNumberOfColumns);
		
		driver.quit();	
		
	}

}
