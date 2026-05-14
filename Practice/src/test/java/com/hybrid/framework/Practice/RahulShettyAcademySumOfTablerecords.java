package com.hybrid.framework.Practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import junit.framework.Assert;

public class RahulShettyAcademySumOfTablerecords {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		List<WebElement> list= driver.findElements(By.xpath("//tr/td[4]"));
		
		int sum=0;
		for(int i=0;i<list.size()-1;i++)
		{
			System.out.println(list.get(i).getText());
			sum= sum+ Integer.parseInt(list.get(i).getText());
		}
		
		System.out.println("Sum of all elements   : "+sum);
		
		String str =driver.findElement(By.xpath("//div[@class='totalAmount']")).getText();
		int expected = Integer.parseInt(str.split(":")[1].trim());
		System.out.println("str" +str);
		
		Assert.assertEquals(expected, sum);
		
	

		

	}

}
