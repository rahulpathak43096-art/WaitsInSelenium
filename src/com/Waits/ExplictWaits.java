package com.Waits;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import library.Reusability;
import utility.Helper;

public class ExplictWaits {
	
	public WebDriver driver;
	@BeforeTest
	public void setup() {
		driver=Helper.startBrowser("Chrome");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	@Test
	public void ScrollDemo() throws Exception {
//		driver.get("https://www.google.com/");
		driver.get("https://www.easycalculation.com/");
		Reusability.capturesscreenshot(driver, "1. Launch Application - TakeScreenshot");
		driver.findElement(By.name("q")).sendKeys("Banglore"+ Keys.ENTER);
//		driver.findElement(By.xpath("//span[@class='KlpaXd z1asCe MZy1Rb']//*[name()='svg']")).click();
		Reusability.capturesscreenshot(driver, "2. Enter Name - TakeScreenshot");

		
		WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(10));
		WebElement mylink= wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("a[href='#']")));
		mylink.click();
		Reusability.capturesscreenshot(driver, "3. Launch Application - TakeScreenshot");

		
	}
	@AfterMethod
	public void tearDown() {
		driver.quit();
	
}
}