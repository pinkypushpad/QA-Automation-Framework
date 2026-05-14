package com.hybrid.framework.Practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class RahulShettyAcademyCheckbox {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
	      
        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));    
        driver.manage().window().maximize();
        
        System.out.println(driver.findElement(By.cssSelector("div[id*='SeniorCitizenDiv']")).isSelected());
        driver.findElement(By.cssSelector("div[id*='SeniorCitizenDiv']")).click();
        System.out.println(driver.findElement(By.cssSelector("div[id*='SeniorCitizenDiv']")).isSelected());        
        //count the total number of checkbox present in screen
        
        int totalCheckbox=driver.findElements(By.xpath("//input[@type='checkbox']")).size();
        System.out.print("totalCheckbox :"+ totalCheckbox);
        
        Assert.assertFalse(driver.findElement(By.cssSelector("div[id*='SeniorCitizenDiv']")).isSelected());
        
        System.out.print("After assertion");
        driver.quit();
        
	}

}
