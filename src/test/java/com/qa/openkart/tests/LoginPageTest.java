package com.qa.openkart.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.openkart.base.BaseTest;
import com.qa.openkart.constants.AppConstants;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Issue;
import io.qameta.allure.Link;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

@Epic("Epic:")
@Feature("Feature: Login Feature")
@Story("All Login page relatest Story")
@Owner("Prasad Raut")
@Link(name = "Website", url = "https://dev.example.com/")
public class LoginPageTest extends BaseTest {

	@Severity(SeverityLevel.CRITICAL)
	@Description("Login page title test...")
	@Feature("Title test feature")
	@Issue("AUTH-123")
	@Test
	public void getLoginPageTitleTest() {
		String actTitle = loginPage.getLoginPageTitle();
		Assert.assertEquals(actTitle, AppConstants.LOGIN_PAGE_TITLE);
	}

	@Test
	public void getLoginPageUrlTest() {
		String actUrl = loginPage.getLoginPageUrl();
		Assert.assertTrue(actUrl.contains(AppConstants.LOGIN_PAGE_FRACTION_URL));
	}

	@Test
	public void forgetPwdLinkExistTest() {
		Assert.assertTrue(loginPage.isForgetPwdLinkExist());
	}

	@Test
	public void pageLogoExistTest() {
		Assert.assertTrue(loginPage.isPageLogoExist());
	}

	@Test(priority = Integer.MAX_VALUE)
	public void doLoginTest() {
		accPage = loginPage.doLogin(prop.getProperty("username"), prop.getProperty("password"));
		Assert.assertEquals(accPage.getAccountsPageTitle(), AppConstants.ACCOUNT_PAGE_TITLE);
	}
}
