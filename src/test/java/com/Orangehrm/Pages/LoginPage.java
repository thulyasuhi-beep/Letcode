package com.Orangehrm.Pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import com.Orangehrm.Utils.BasePage;


public class LoginPage extends BasePage{
	WebDriver driver;
	public LoginPage(WebDriver driver){
	this.driver=driver;
	}
	By email=By.xpath("//input[@placeholder='Benutzername']");
    By passwordL=By.xpath("//input[@placeholder='Passwort']");
    By login=By.xpath("//button[text()=' Login ']");
    By dash=By.xpath("//h6[text()='Dashboard']");
    public void enterEmail(String emailname) {
    	super.enterText(email,emailname);
    }
    
    public void enterPassword(String password) {
    	super.enterText(passwordL,password);
    }
    public void clickElement() {
    	super.clickButton(login);
    }
    
    public void validationDashboard(String actualdata) {
      String data=super.getContext(dash);
      Assert.assertEquals(data,actualdata );
    
    }
}


