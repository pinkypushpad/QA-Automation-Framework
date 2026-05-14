package com.hybrid.framework.Practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import junit.framework.Assert;

public class RahulshettyAcademyDropdown {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();

		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		driver.manage().window().maximize();

		WebDriverWait webwait = new WebDriverWait(driver, Duration.ofSeconds(2));
		webwait.until(ExpectedConditions.visibilityOfElementLocated(By.id("divpaxinfo")));

		driver.findElement(By.xpath("//div[@id='divpaxinfo']")).click();

		int i = 4;
		while (i > 0) {
			driver.findElement(By.id("hrefIncAdt")).click();
			i--;
		}

		System.out.println(" added  " + driver.findElement(By.className("paxinfo")).getText());
		Assert.assertEquals(driver.findElement(By.className("paxinfo")).getText(), "5 Adult");
		System.out.println(" added  " + driver.findElement(By.className("paxinfo")).getText());
		driver.quit();

	}

}
