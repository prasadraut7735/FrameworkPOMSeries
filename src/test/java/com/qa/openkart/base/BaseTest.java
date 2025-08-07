package com.qa.openkart.base;

import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.asserts.SoftAssert;

import com.qa.openkart.factory.DriverFactory;
import com.qa.openkart.pages.AccountsPage;
import com.qa.openkart.pages.LoginPage;
import com.qa.openkart.pages.ProductInfoPage;
import com.qa.openkart.pages.RegisterPage;
import com.qa.openkart.pages.ResultsPage;

public class BaseTest {

	protected LoginPage loginPage;
	protected Properties prop;
	protected AccountsPage accPage;
	protected ResultsPage resultsPage;
	protected ProductInfoPage prodInfoPage;
	protected RegisterPage registerPage;
	protected SoftAssert softAssert;

	DriverFactory df;
	WebDriver driver;

	@Parameters({ "browser" })
	@BeforeTest
	public void setUp(@Optional("chrome") String browseName) {
		df = new DriverFactory();
		prop = df.iniProperties();

		// Check if browser parameter is coming... from TestNG.xml
		if (browseName != null) {
			prop.setProperty("browser", browseName);
		}

		driver = df.iniDriver(prop);
		loginPage = new LoginPage(driver);
		softAssert = new SoftAssert();
	}

	@AfterTest
	public void tearDown() {
		driver.quit();
	}

}
