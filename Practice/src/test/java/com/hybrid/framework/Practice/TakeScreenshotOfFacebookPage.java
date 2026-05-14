package com.hybrid.framework.Practice;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TakeScreenshotOfFacebookPage {

    public static void main(String arg[]) throws IOException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.linkedin.com/feed/update/urn:li:activity:7442053096324882432/?originTrackingId=oRcQ2fIkF3RqoVNfk0Khfg%3D%3D");
        driver.manage().window().maximize();

        TakesScreenshot sc = (TakesScreenshot) driver;
        File src = sc.getScreenshotAs(OutputType.FILE);
        File dest = new File("/Users/pinkypushpad/Desktop/AllEclipseProjects/AutomationFramework/Practice/Screenshots"+Math.random()+".png");
        // 🔥 IMPORTANT LINE
        dest.getParentFile().mkdirs();
        FileUtils.copyFile(src, dest);

        System.out.println("Saved at: " + dest.getAbsolutePath());
        driver.quit();
    }
}