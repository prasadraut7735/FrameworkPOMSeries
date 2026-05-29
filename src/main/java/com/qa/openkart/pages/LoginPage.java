package com.qa.openkart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.qa.openkart.constants.AppConstants;
import com.qa.openkart.utils.ElementUtil;

import io.qameta.allure.Description;
import io.qameta.allure.Step;

public class LoginPage {

	private WebDriver driver;
	private ElementUtil eleUtil;
	// Private by locator: Page Object
	private By emailAdd = By.cssSelector("#input-email");
	private By pass = By.cssSelector("#input-password");
	private By loginBtn = By.cssSelector(".btn-primary[value='Login']");
	private By forgetPwdLink = By.linkText("Forgotten Password");
	private By logo = By.cssSelector(".img-responsive");
	private By registerLink = By.linkText("Register");

	// Public page constant...
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		eleUtil = new ElementUtil(driver);
	}

	// Public page actions/methods
	@Step("Getting Login Page Title")
	public String getLoginPageTitle() {
		String title = eleUtil.waitForTitleContainsAndReturn(AppConstants.LOGIN_PAGE_TITLE,
				AppConstants.DEFAULT_SHORT_TIME_OUT);
		System.out.println("Login page title is: " + title);
		return title;
	}

	@Step("Getting Login Page URL")
	public String getLoginPageUrl() {
		String url = eleUtil.waitForURLContainsAndReturn(AppConstants.LOGIN_PAGE_FRACTION_URL,
				AppConstants.DEFAULT_SHORT_TIME_OUT);
		System.out.println("Login page url is :" + url);
		return url;
	}

	@Step("Checking is forget PWD link exist")
	public boolean isForgetPwdLinkExist() {
		return eleUtil.isElementDisplayed(forgetPwdLink);
	}

	public boolean isPageLogoExist() {
		return eleUtil.isElementDisplayed(logo);
	}

	@Step("Login page username: {0} and password: {1}")
	public AccountsPage doLogin(String username, String password) {
		eleUtil.waitForElementVisibility(emailAdd, AppConstants.DEFAULT_MEDIUM_TIME_OUT).sendKeys(username);
		eleUtil.doSendkeys(pass, password);
		eleUtil.doClickElement(loginBtn);
		return new AccountsPage(driver);
	}

	public RegisterPage navigateToRegisterPage() {
		eleUtil.doClickElement(registerLink);
		return new RegisterPage(driver);
	}
}
