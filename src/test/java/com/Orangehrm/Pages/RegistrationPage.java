package com.Orangehrm.Pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.Orangehrm.Utils.BasePage;

public class RegistrationPage extends BasePage {
		WebDriver driver;
		public RegistrationPage(WebDriver driver){
		this.driver=driver;
		}
	  By gender= By.id("//input[@id='gender-female']");
	  By register=By.xpath("//a[text()='Register']");
	  By firstname=By.name("//input[@name='FirstName']");
	  By lastname=By.name("//input[@name='LastName']");
	  By emailaddress=By.name("//input[@name='Email']");
	  By companyname=By.name("//input[@name='Company']");
	  By passwordl=By.name("//input[@name='Password']");
	  By confirmpasswrdl=By.name("//input[@name='ConfirmPassword']");
	  By steller=By.id("//input[@id='NewsLetterSubscriptions_0__IsActive']");
	  By registerbutton=By.xpath("//button[text()='Register']");
	  
	  public void clickregister() {
	    	super.clickButton(register);
	    }
	  
	  public void clickgender() {
	    	super.clickButton(gender);
	    }
	 
	  public void enterfirstname(String first) {
	    	super.enterText(firstname, first);;
	    }
	  
	  public void enteremail(String last) {
	    	super.enterText(lastname, last);;
	    }
	  
	  public void enterlastname(String email) {
	    	super.enterText(emailaddress, email);;
	    }
	  
	 
	  
	  public void entercompany(String company) {
	    	super.enterText(companyname, company);;
	    }
	  
	  public void newsteller() {
	    	super.clickButton(steller);
	    }
	  
	  public void enterpassword(String password) {
	    	super.enterText(passwordl, password);;
	    }
	  
	  public void enterconfirmpassword(String conpassword) {
	    	super.enterText(confirmpasswrdl, conpassword);;
	    }
	  
	  public void clickregisterf() {
	    	super.clickButton(registerbutton);
	    }
	  
	  
}
