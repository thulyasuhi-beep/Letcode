package com.Orangehrm.Testscript;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;
import com.Orangehrm.Pages.RegistrationPage;
import com.Orangehrm.Utils.BasePage;
import com.Orangehrm.Utils.Propertydata;

public class RegistrationTest {
	WebDriver driver;
	@BeforeSuite	
	public void setup() throws Exception {
	String browsername=	Propertydata.getData("config", "Chrome");
	System.out.println(browsername);
	driver = BasePage.launchBrowser(browsername);
	String url=Propertydata.getData("config", "url");
	BasePage.openUrl(url);
	}
	@AfterSuite
	public void tearDown() {
		BasePage.closeBrowser();
	}
	
	@Test
	public void validRegistration() throws Exception {
		RegistrationPage page=new RegistrationPage(driver);
		page.clickregister();
		page.clickgender();
		page.enterfirstname(Propertydata.getData("config", "first"));
		page.enterlastname(Propertydata.getData("config", "last"));
		page.enteremail(Propertydata.getData("config", "email"));
		page.entercompany(Propertydata.getData("config", "company"));
		page.newsteller();
		page.enterpassword(Propertydata.getData("config", "password"));
		page.enterconfirmpassword(Propertydata.getData("config", "conpassword"));
		page.clickregisterf();
		
		
	}

}



