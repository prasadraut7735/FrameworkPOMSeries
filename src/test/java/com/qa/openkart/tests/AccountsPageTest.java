package com.qa.openkart.tests;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qa.openkart.base.BaseTest;
import com.qa.openkart.constants.AppConstants;

public class AccountsPageTest extends BaseTest {

	@BeforeClass
	public void accSetUp() {
		accPage = loginPage.doLogin(prop.getProperty("username"), prop.getProperty("password"));
	}

	@Test
	public void getAccountPageTitleTest() {
		String actTitle = accPage.getAccountsPageTitle();
		Assert.assertEquals(actTitle, AppConstants.ACCOUNT_PAGE_TITLE);
	}

	@Test
	public void getAccoutPageUrlTest() {
		String actUrl = accPage.getAccountsPageUrl();
		Assert.assertTrue(actUrl.contains(AppConstants.ACC_PAGE_FRACTION_URL));
	}

	@Test
	public void isLogoutLinkExistTest() {
		Assert.assertTrue(accPage.isLogoutLinkExist());
	}

	@Test
	public void getHeadersListTest() {
		List<String> actHeaderList = accPage.getAccPageHeadersList();
		Assert.assertEquals(actHeaderList, AppConstants.EXPECTED_HEADER_LIST);
	}

	@DataProvider
	public Object getSearchKey() {
		return new Object[][] { { "Macbook", 3 }, { "imac", 1 } };
	}

	@Test(dataProvider = "getSearchKey")
	public void searchCountTest(String searchKey, int count) {
		resultsPage = accPage.doSearch(searchKey);
		Assert.assertEquals(resultsPage.getSearchResultsCount(), count);
	}

	@DataProvider
	public Object getSearchData() {
		return new Object[][] { { "Macbook", "MacBook Pro" }, { "Macbook", "MacBook Air" }, { "Macbook", "MacBook" },
				{ "Imac", "iMac" }, { "Samsung", "Samsung SyncMaster 941BW" },
				{ "Samsung", "Samsung Galaxy Tab 10.1" } };
	}

	@Test(dataProvider = "getSearchData")
	public void selectTest(String searchKey, String productName) {
		resultsPage = accPage.doSearch(searchKey);
		prodInfoPage = resultsPage.selectTheProduct(productName);
		Assert.assertEquals(prodInfoPage.getProductHeader(), productName);
	}

}
