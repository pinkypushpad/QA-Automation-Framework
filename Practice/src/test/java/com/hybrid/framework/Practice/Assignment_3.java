package com.hybrid.framework.Practice;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assignment_3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		driver.findElement(By.id("checkBoxOption2")).click();
		System.out.println("value of :  "+driver.findElement(By.xpath("//label[@for='benz']")).getText());
		
		String value = driver.findElement(By.xpath("//label[@for='benz']")).getText();
		
        Select slt = new Select(driver.findElement(By.id("dropdown-class-example")));
   
        slt.selectByVisibleText(value);
        System.out.println("Print selected value    :"+slt.getFirstSelectedOption().getText());
        
        driver.findElement(By.xpath("//input[@id='name']")).sendKeys(value);
        driver.findElement(By.id("alertbtn")).click();
        System.out.println("Clciked on alert popup");
        
        
       String alertStr= driver.switchTo().alert().getText();
       if(alertStr.contains(value))
        {
       System.out.println("Alert popup value:    "+value);
        }
        driver.close();
  
	}

}
