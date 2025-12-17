package com.crm.baseClass;


import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import com.crm.fileUtility.ReadFile;


public class Base{
	public static WebDriver driver;
	@BeforeClass
	public void preCondition() throws IOException {
		String browser = ReadFile.getData("browser");
		String url =ReadFile.getData("url");
		
		if(browser.equalsIgnoreCase("chrome"))
			driver=new ChromeDriver();
		
		else if (browser.equalsIgnoreCase("safari")) {
			driver= new SafariDriver();	
			
		}
		else if (browser.equalsIgnoreCase("edge")) {
			driver= new EdgeDriver();			
		}
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(url);
	}
	@BeforeMethod
	public void login() throws InterruptedException {
		WebElement usernameField = driver.findElement(By.name("username"));
		usernameField.sendKeys("Admin");
		Thread.sleep(1000);
		WebElement passwordField = driver.findElement(By.name("password"));
		passwordField.sendKeys("admin123");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[text()='oxd-button']")).click();	
	}
	@AfterMethod
	public void logout() {
		 driver.findElement(By.xpath("//p[text()=\"usertest001 mp\"]")).click();
		 driver.findElement(By.xpath("//a[text()=\"Logout\"]")).click();
	}
	@AfterClass
	public void postCondition() throws InterruptedException {
		Thread.sleep(1000);
		driver.quit();
	}
}
