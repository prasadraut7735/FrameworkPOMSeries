package com.qa.openkart.pages;

import java.util.ArrayList;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.qa.openkart.constants.AppConstants;
import com.qa.openkart.utils.ElementUtil;

public class AccountsPage {

	private WebDriver driver;
	private ElementUtil eleUtil;

	private By logout = By.linkText("Logout");
	private By headers = By.xpath("//div[@id='content']/h2");
	private By search = By.name("search");
	private By searchBtn = By.cssSelector("#search button");

	public AccountsPage(WebDriver driver) {
		this.driver = driver;
		eleUtil = new ElementUtil(driver);
	}

	public String getAccountsPageTitle() {
		String title = eleUtil.waitForTitleContainsAndReturn(AppConstants.ACCOUNT_PAGE_TITLE,
				AppConstants.DEFAULT_SHORT_TIME_OUT);
		System.out.println("Accounts page title is: " + title);
		return title;
	}

	public String getAccountsPageUrl() {
		String url = eleUtil.waitForURLContainsAndReturn(AppConstants.ACC_PAGE_FRACTION_URL,
				AppConstants.DEFAULT_SHORT_TIME_OUT);
		System.out.println("Accounts page url is: " + url);
		return url;
	}

	public boolean isLogoutLinkExist() {
		return eleUtil.isElementDisplayed(logout);
	}

	public List<String> getAccPageHeadersList() {
		List<WebElement> headersList = eleUtil.waitForElementsVisible(headers, AppConstants.DEFAULT_SHORT_TIME_OUT);
		List<String> headersValueList = new ArrayList<String>();
		for (WebElement e : headersList) {
			String list = e.getText();
			headersValueList.add(list);
		}
		return headersValueList;
	}

	public ResultsPage doSearch(String searchText) {
		System.out.println("Search Texr is: " + searchText);
		WebElement searchResult = eleUtil.waitForElementVisibility(search, AppConstants.DEFAULT_SHORT_TIME_OUT);
		searchResult.clear();
		searchResult.sendKeys(searchText);
		eleUtil.doClickElement(searchBtn);
		return new ResultsPage(driver);
	}

}
