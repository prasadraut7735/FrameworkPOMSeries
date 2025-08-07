package com.qa.openkart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.qa.openkart.constants.AppConstants;
import com.qa.openkart.utils.ElementUtil;

public class ResultsPage {
	private WebDriver driver;
	private ElementUtil eleUtil;

	private By searchPageHeader = By.cssSelector("div#content h2");
	private By results = By.cssSelector("div.product-thumb");

	public ResultsPage(WebDriver driver) {
		this.driver = driver;
		eleUtil = new ElementUtil(driver);

	}

	public String getResultsPageTitle() {
		String actTitle = eleUtil.waitForTitleContainsAndReturn(AppConstants.RESULTS_PAGE_TITLE,
				AppConstants.DEFAULT_SHORT_TIME_OUT);
		System.out.println("Results Page Title is: " + actTitle);
		return actTitle;
	}

	public String getSearchPageHeader() {
		String headerValue = eleUtil.waitForElementVisibility(searchPageHeader, AppConstants.DEFAULT_SHORT_TIME_OUT)
				.getText();
		System.out.println("Search Page Header value is: " + headerValue);
		return headerValue;
	}

	public int getSearchResultsCount() {
		int headerCount = eleUtil.waitForElementsVisible(results, AppConstants.DEFAULT_LONG_TIME_OUT).size();
		return headerCount;
	}

	public ProductInfoPage selectTheProduct(String productName) {
		eleUtil.doClickElement(By.linkText(productName));
		return new ProductInfoPage(driver);
	}
}
