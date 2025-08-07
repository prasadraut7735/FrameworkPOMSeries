package com.qa.openkart.pages;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.qa.openkart.constants.AppConstants;
import com.qa.openkart.utils.ElementUtil;

public class ProductInfoPage {

	private WebDriver driver;
	private ElementUtil eleUtil;

	private By productHeader = By.cssSelector("div#content h1");
	private By productMetaData = By.xpath("(//div[@id='content']//ul[@class='list-unstyled'])[1]/li");
	private By productPriceData = By.xpath("(//div[@id='content']//ul[@class='list-unstyled'])[2]/li");
	private By productImages = By.cssSelector(".thumbnails >li>a>img");

	public ProductInfoPage(WebDriver driver) {
		this.driver = driver;
		eleUtil = new ElementUtil(driver);
	}

	public String getProductHeader() {
		String header = eleUtil.waitForElementVisibility(productHeader, AppConstants.DEFAULT_SHORT_TIME_OUT).getText();
		System.out.println("Product header is: " + header);
		return header;
	}

	private Map<String, String> productMap;

//	Brand: Apple
//	Product Code: Product 18
//	Reward Points: 800
//	Availability: Out Of Stock

	public void getProductMetaData() {
		List<WebElement> metaList = eleUtil.getElements(productMetaData);
		for (WebElement meta : metaList) {
			String metatext = meta.getText();
			String metaData[] = metatext.split(":");
			String metaKey = metaData[0].trim();
			String metaValue = metaData[1].trim();
			productMap.put(metaKey, metaValue);
		}
	}

//	$2,000.00
//	Ex Tax: $2,000.00

	public void getProductPrice() {
		List<WebElement> priceList = eleUtil.getElements(productPriceData);
		String price = priceList.get(0).getText();
		String exTaxPrice = priceList.get(1).getText().split(":")[1].trim();
		productMap.put("ProductPrice", price);
		productMap.put("ProductExtTaxPrice", exTaxPrice);
	}

	public Map<String, String> getProductData() {
		productMap = new HashMap<String, String>(); //No order
		// productMap = new LinkedHashMap<String, String>(); //Maintain insertion order
		// productMap = new TreeMap<String, String>(); //Maintain Alphabetic order
		productMap.put("ProductHeader", getProductHeader());
		getProductMetaData();
		getProductPrice();
		return productMap;
	}

	public int getProductImagesCount() {
		int imageCount = eleUtil.waitForElementsVisible(productImages, AppConstants.DEFAULT_MEDIUM_TIME_OUT).size();
		System.out.println("Image Count is: " + imageCount);
		return imageCount;
	}
}
