package com.qa.openkart.tests;

import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qa.openkart.base.BaseTest;

public class ProductInfoPageTest extends BaseTest {

	@BeforeTest
	public void productInfoSetup() {
		accPage = loginPage.doLogin(prop.getProperty("username"), prop.getProperty("password"));
	}

	@Test
	public void productHeaderTest() {
		resultsPage = accPage.doSearch("macbook");
		prodInfoPage = resultsPage.selectTheProduct("MacBook Pro");
		Assert.assertEquals(prodInfoPage.getProductHeader(), "MacBook Pro");
	}

	@Test
	public void productInfoTest() {
		resultsPage = accPage.doSearch("macbook");
		prodInfoPage = resultsPage.selectTheProduct("MacBook Pro");
		Map<String, String> actData = prodInfoPage.getProductData();

		softAssert.assertEquals(actData.get("Brand"), "Apple");
		softAssert.assertEquals(actData.get("Product Code"), "Product 18");
		softAssert.assertEquals(actData.get("Reward Points"), "800");
		softAssert.assertEquals(actData.get("Availability"), "Out Of Stock");
		softAssert.assertEquals(actData.get("ProductPrice"), "$2,000.00");
		softAssert.assertEquals(actData.get("ProductExtTaxPrice"), "$2,000.00");
		softAssert.assertAll();
	}

	@DataProvider
	public Object productImageCountData() {
		return new Object [][] {
			{ "Macbook", "MacBook Pro", 4}, 
			{ "Macbook", "MacBook Air", 4}, 
			{ "Macbook", "MacBook", 5},
			{ "Imac", "iMac", 3}, 
			{ "Samsung", "Samsung SyncMaster 941BW", 1},
			{ "Samsung", "Samsung Galaxy Tab 10.1", 7} ,
		};
	}
	
	@Test(dataProvider = "productImageCountData")
	public void getProductImageCountTest(String baseProduct,String subProduct, int subProductImageCount) {
		resultsPage = accPage.doSearch(baseProduct);
		prodInfoPage = resultsPage.selectTheProduct(subProduct);
		Assert.assertEquals(prodInfoPage.getProductImagesCount(), subProductImageCount);
	}
}
