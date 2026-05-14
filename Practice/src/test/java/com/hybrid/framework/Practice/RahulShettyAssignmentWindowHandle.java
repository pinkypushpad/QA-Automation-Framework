package com.hybrid.framework.Practice;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RahulShettyAssignmentWindowHandle {
	
	
	public static void main(String arg[])
	{
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://the-internet.herokuapp.com/");
		driver.findElement(By.xpath("//a[normalize-space()='Multiple Windows']")).click();
		driver.findElement(By.xpath("//div/a[normalize-space()='Click Here']")).click();
		
		
		Set<String>windo=driver.getWindowHandles();
		Iterator<String> it = windo.iterator();
		
		String paarentId = it.next();
		String childId = it.next();
		
		
		driver.switchTo().window(childId);
		String childwindowText=driver.findElement(By.xpath("//div/h3[normalize-space()='New Window']")).getText();
		
		System.out.println("childwindowText   :"+childwindowText);
		
		driver.switchTo().window(paarentId);
		
		String parentWindotext=driver.findElement(By.xpath("//div/h3[normalize-space()='Opening a new window']")).getText();
		System.out.println("parentWindotext   :"+parentWindotext);
		
		driver.quit();


		
		
		
		
		
		
		
		
		
		
		
		
	}

}
