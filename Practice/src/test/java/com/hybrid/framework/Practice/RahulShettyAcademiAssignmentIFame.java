package com.hybrid.framework.Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RahulShettyAcademiAssignmentIFame {

	public static void main(String[] args) {
		

		WebDriver driver = new ChromeDriver();
		driver.get("http://the-internet.herokuapp.com/");
		driver.findElement(By.xpath("//ul/li/a[normalize-space()='Nested Frames']")).click();
		
		driver.switchTo().frame("frame-top");
		driver.switchTo().frame("frame-middle");
		String middleframeTExtValue= driver.findElement(By.xpath("//div[@id='content']")).getText();
		System.out.println("middleframeTExtValue :  "+middleframeTExtValue);
		
		driver.quit();

 
		
	}

}
