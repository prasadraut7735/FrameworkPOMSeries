package com.qa.openkart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.qa.openkart.constants.AppConstants;
import com.qa.openkart.utils.ElementUtil;

public class RegisterPage {

	private WebDriver driver;
	private ElementUtil eleUtil;

	private By firstName = By.id("input-firstname");
	private By lastName = By.id("input-lastname");
	private By emailID = By.id("input-email");
	private By telephoneNmb = By.id("input-telephone");
	private By pwd = By.id("input-password");
	private By cfmPwd = By.id("input-confirm");
	private By subscribeYes = By.xpath("(//label[@class='radio-inline'])[position()=1]/input[@type='radio']");
	private By subscribeNo = By.xpath("(//label[@class='radio-inline'])[position()=2]/input[@type='radio']");
	private By agreeCheckbox = By.name("agree");
	private By continueBtn = By.cssSelector("input[type='submit']");
	private By successMessage = By.cssSelector("div#content h1");
	private By logout = By.linkText("Logout");
	private By registerLink = By.linkText("Register");

	public RegisterPage(WebDriver driver) {
		this.driver = driver;
		eleUtil = new ElementUtil(driver);
	}

	public boolean registerTheUser(String inputFirstName, String inputLasttName, String inputEmailID,
			String inputTelephoneNmb, String inputPwd, String inputCfmPwd, String subscribe) {
		eleUtil.waitForElementVisibility(firstName, AppConstants.DEFAULT_SHORT_TIME_OUT).sendKeys(inputFirstName);
		eleUtil.doSendkeys(lastName, inputLasttName);
		eleUtil.doSendkeys(emailID, inputEmailID);
		eleUtil.doSendkeys(telephoneNmb, inputTelephoneNmb);
		eleUtil.doSendkeys(pwd, inputPwd);
		eleUtil.doSendkeys(cfmPwd, inputCfmPwd);

		if (subscribe.equalsIgnoreCase("Yes")) {
			eleUtil.doClickElement(subscribeYes);
		} else {
			eleUtil.doClickElement(subscribeNo);
		}

		eleUtil.doClickElement(agreeCheckbox);
		eleUtil.doClickElement(continueBtn);

		String successRegMessage = eleUtil.waitForElementVisibility(successMessage, AppConstants.DEFAULT_SHORT_TIME_OUT)
				.getText();
		System.out.println(successRegMessage);

		if (successRegMessage.contains(AppConstants.USER_REGISTER_SUCCESS_MESSAGE)) {
			eleUtil.doClickElement(logout);
			eleUtil.doClickElement(registerLink);
			return true;
		} else {
			return false;
		}

	}

}
