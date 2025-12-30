package com.Waits;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import utility.Helper;

public class ImplicitWaits {
	public class ExplictWaits {
		public WebDriver driver;
		
		@Test
		public void DemoExplicit() {
			driver = Helper.startBrowser("Chrome");
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			
			driver.get("https://www.google.com/");
			driver.findElement(By.name("q")).sendKeys("easemytrip"+Keys.ENTER);
		}

     }
}
