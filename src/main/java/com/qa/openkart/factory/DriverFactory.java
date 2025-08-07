package com.qa.openkart.factory;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.safari.SafariDriver;

import com.qa.openkart.exceptions.BrowserException;
import com.qa.openkart.exceptions.FrameWorkException;

public class DriverFactory {

	WebDriver driver;
	Properties prop;
	public static String isHighlight;
	public static ThreadLocal<WebDriver> tLDriver = new ThreadLocal<WebDriver>();

	/**
	 * This method is used to initialize the driver based on the name of the browser
	 * 
	 * @param browserName
	 * @return driver
	 */
	public WebDriver iniDriver(Properties prop) {

		String browserName = prop.getProperty("browser");
		System.out.println("Enter browser name is: " + browserName);

		isHighlight = prop.getProperty("highlight");

		OptionsManager optionManager = new OptionsManager(prop);

		switch (browserName.toLowerCase().trim()) {
		case "chrome":
			// driver = new ChromeDriver(optionManager.getChromeOptions());
			tLDriver.set(new ChromeDriver(optionManager.getChromeOptions()));
			break;

		case "edge":
			// driver = new EdgeDriver(optionManager.getEdgeOptions());
			tLDriver.set(new EdgeDriver(optionManager.getEdgeOptions()));
			break;

		case "firefox":
			// driver = new FirefoxDriver(optionManager.getFirefoxOptions());
			tLDriver.set(new FirefoxDriver(optionManager.getFirefoxOptions()));
			break;

		case "safari":
			// driver = new SafariDriver();
			tLDriver.set(new SafariDriver());
			break;

		default:
			throw new BrowserException("==========INVALID BROWSER=========");
		}

		getDriver().manage().window().maximize();
		getDriver().manage().deleteAllCookies();
		getDriver().get(prop.getProperty("url"));
		return getDriver();
	}

	public static WebDriver getDriver() {
		return tLDriver.get();
	}

	public Properties iniProperties() {
		prop = new Properties();
		FileInputStream ip = null;

		try {
			ip = new FileInputStream("./src/test/resources/config/config.properties");
			String envName = System.getProperty("env");
			System.out.println("Environment name is: " + envName);

			if (envName == null) {
				System.out.println("Environment name is null... hence running on default QA environment: " + envName);
				ip = new FileInputStream("./src/test/resources/config/config.properties");
			} else {
				switch (envName.toLowerCase().trim()) {
				case "qa":
					ip = new FileInputStream("./src/test/resources/config/config.properties");
					break;
				case "int01":
					ip = new FileInputStream("./src/test/resources/config/int.config.properties");
					break;
				case "sit01":
					ip = new FileInputStream("./src/test/resources/config/sit.config.properties");
					break;
				case "uat01":
					ip = new FileInputStream("./src/test/resources/config/uat.config.properties");
					break;
				case "production":
					ip = new FileInputStream("./src/test/resources/config/production.config.properties");
					break;
				default:
					System.out.println("Please enter the right browser: " + envName);
					throw new FrameWorkException("INVALID BROWSER");
				}
			}
			prop.load(ip);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		return prop;
	}

	/**
	 * TakeScreenshot
	 * 
	 * @param methodName
	 * @return
	 */

	public static String getScreenshot(String methodName) {
		File srcFile = ((TakesScreenshot) getDriver()).getScreenshotAs(OutputType.FILE); // temp dir
		String path = System.getProperty("user.dir") + "/screenshot/" + methodName + "_" + System.currentTimeMillis()
				+ ".png";
		File destination = new File(path);
		try {
			FileHandler.copy(srcFile, destination);
		} catch (IOException e) {
			e.printStackTrace();
		}
		return path;
	}

}
