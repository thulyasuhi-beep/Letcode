package com.Orangehrm.Utils;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BasePage {
public static WebDriver driver; //declaraisastion
public static ChromeOptions chromeopt;
	public static WebDriver launchBrowser(String browsername) {
		if(browsername.equals("chrome")) {
			driver = new ChromeDriver(chromeopt);
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		}
		else if(browsername.equals("edge")) {
			driver = new EdgeDriver();
		}
		else {
			driver = new FirefoxDriver();
		}
		
		return driver;
		
	}
	public static void openUrl(String url) {
		driver.get(url);
	}
	
	public static void closeBrowser() {
		driver.close();
	}
	
	public void enterText(By by,String email) {
		driver.findElement(by).sendKeys(email);
		
	}
	public void clickButton(By by) {
		driver.findElement(by).click();
	}
	
	public String getContext(By by) {
		 return driver.findElement(by).getText();
		
	}

}
