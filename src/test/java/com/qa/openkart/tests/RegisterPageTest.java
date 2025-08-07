package com.qa.openkart.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qa.openkart.base.BaseTest;
import com.qa.openkart.utils.ExcelUtil;

public class RegisterPageTest extends BaseTest {

	@BeforeClass
	public void regSetup() {
		registerPage = loginPage.navigateToRegisterPage();
	}

	@DataProvider
	public Object registerUserData() {
		return new Object[][] { { "user1", "last1", "0000000001", "Password1", "Password1", "No"},
				{ "user2", "last2", "0000000002", "Password1", "Password1", "Yes" },
				{ "user3", "last3", "0000000003", "Password1", "Password1", "No" },
				{ "user4", "last4", "0000000004", "Password1", "Password1", "Yes" },
				{ "user5", "last5", "0000000005", "Password1", "Password1", "No" } };
	}

	public String getRandomEmail() {
		return "Test" + System.currentTimeMillis() + "@gmail.com";
	}

	@DataProvider
	public Object[][] getDataFromExcel() {
		return ExcelUtil.getExcelData("register");
	}

	@Test(dataProvider = "getDataFromExcel")
	public void userRegistration(String fname, String lName, String teleNumber, String pwd1, String pwdCfm,
			String subscribe) {
		Assert.assertTrue(
				registerPage.registerTheUser(fname, lName, getRandomEmail(), teleNumber, pwd1, pwdCfm, subscribe));
	}
}
