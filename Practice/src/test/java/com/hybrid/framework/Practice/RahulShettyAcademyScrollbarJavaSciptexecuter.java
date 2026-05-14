package com.hybrid.framework.Practice;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RahulShettyAcademyScrollbarJavaSciptexecuter {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		
		WebDriver driver = new ChromeDriver();
		
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");	
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		//scroll on page
        js.executeScript("window.scrollBy(0,500)");
        //but when having scroll withing scroll
        
        Thread.sleep(3000);
        
        js.executeScript("document.querySelector('.tableFixHead').scrollTop=5000");
        
        
        
        
		

	}

}
