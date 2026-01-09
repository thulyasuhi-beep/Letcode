package com.Orangehrm.Testscript;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

import com.Orangehrm.Pages.LoginPage;
import com.Orangehrm.Utils.BasePage;
import com.Orangehrm.Utils.DataConfigConstext;
import com.Orangehrm.Utils.Propertydata;

public class LoginTest {
	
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
	public void validLogin() throws Exception {
		LoginPage page=new LoginPage(driver);
		page.enterEmail(Propertydata.getData("config", "username"));
		page.enterPassword(Propertydata.getData("config", "password"));
		page.clickElement();
		page.validationDashboard(DataConfigConstext.dashboardMessage);
	}

}
