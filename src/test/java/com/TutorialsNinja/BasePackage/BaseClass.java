package com.TutorialsNinja.BasePackage;

import java.time.Duration;
import java.util.logging.Logger;

import org.apache.log4j.PropertyConfigurator;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {
	public static WebDriver driver = null;
	public static Logger log = Logger.getLogger("TutorialsNinja");

	@BeforeMethod
	public void setUp() {
		PropertyConfigurator.configure("log4j.properties");

		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		log.info("Chrome browser initialized");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		log.info("wait applied");
		driver.manage().window().maximize();
		log.info("Browser maximized");
		// driver.get("");
		log.info("Navigate to the url");
	}

	@AfterMethod
	public void tearDown() {
		if (driver != null) {
			driver.quit();
			log.info("Close the browser");
		}
	}
}
