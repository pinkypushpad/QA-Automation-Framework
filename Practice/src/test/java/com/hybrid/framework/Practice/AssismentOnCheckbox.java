package com.hybrid.framework.Practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import junit.framework.Assert;

public class AssismentOnCheckbox {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
	      
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));    
        driver.manage().window().maximize();
        
        
        driver.findElement(By.cssSelector("input#checkBoxOption1")).click();
        
        System.out.println(" "+driver.findElement(By.cssSelector("input#checkBoxOption1")).isSelected());
        Assert.assertTrue(driver.findElement(By.cssSelector("input#checkBoxOption1")).isSelected());
        driver.findElement(By.cssSelector("input#checkBoxOption1")).click();
        System.out.println(" "+driver.findElement(By.cssSelector("input#checkBoxOption1")).isSelected());
        
        
        //total number of count checkbox present in page
        
         int siz= driver.findElements(By.xpath("//input[@type='checkbox']")).size();
         
         System.out.println("total number of checkboxes present in this page  :"+siz);
         driver.quit();


        
        
        

	}

}
