package com.Tests;

import org.testng.annotations.Test;
import com.pages.DashboardPage;
import com.pages.LoginPage;
import com.Utilities.DPExcel;

public class LoginTest extends BaseTest{
	@Test(description = "verify LoginPage Title")
	public void verifyLoginPage() {
		LoginPage objLogin = new LoginPage(getDriver());
		objLogin.verifyPageTitle();
	}
	
	@Test (dataProvider = "excelData",dataProviderClass = DPExcel.class,description = "Login Test with multiple credentials from Excel")
	public void loginTest(String username, String password) {
		LoginPage objLogin = new LoginPage(getDriver());
		
		objLogin.login(username,password);
		
		if(username.equalsIgnoreCase("Admin")) {
			objLogin.verifyDashboard();
		}
		else {
			objLogin.verifyErrorMessage();
		}
	}

}
