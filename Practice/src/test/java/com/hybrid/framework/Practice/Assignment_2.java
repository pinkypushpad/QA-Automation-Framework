package com.hybrid.framework.Practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import junit.framework.Assert;

public class Assignment_2
{
		
	
public static void main(String name[]) 
{
		
		
		// TODO Auto-generated method stub	
		
     WebDriver driver = new ChromeDriver();
     
     driver.navigate().to("https://rahulshettyacademy.com/angularpractice/");
     
     driver.findElement(By.xpath("//div[@class='form-group']/input[@name='name']")).sendKeys("pinky");
     driver.findElement(By.xpath("//div[@class='form-group']/input[@name='email']")).sendKeys("pushpad");
     driver.findElement(By.cssSelector("input#exampleInputPassword1")).sendKeys("pp@123");
     
     driver.findElement(By.cssSelector("input#exampleCheck1")).click();
     
     Select slc = new Select(driver.findElement(By.xpath("//select[@id='exampleFormControlSelect1']")));
     
     System.out.println("i am here2");

     slc.selectByVisibleText("Female");
     System.out.println("i am here3");
     
     driver.findElement(By.xpath("(//input[@name='bday'])[1]"));
     driver.findElement(By.name("bday")).sendKeys("02/02/1992");



     driver.findElement(By.xpath("//input[@type='submit']")).click();
     
     
     String actual = driver.findElement(By.xpath("//strong[normalize-space()='Success!']")).getText();

     System.out.println(driver.findElement(By.cssSelector(".alert-success")).getText());
     driver.quit();
     
	}

}
