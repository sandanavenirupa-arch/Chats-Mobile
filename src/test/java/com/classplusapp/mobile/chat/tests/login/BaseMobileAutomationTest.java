package com.classplusapp.mobile.chat.tests.login;


import java.io.FileReader;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.BeforeSuite;

import com.classplusapp.vo.MobileConfigurationVO;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.remote.MobileCapabilityType;

public class BaseMobileAutomationTest {
	private static final Logger logger = Logger.getLogger(BaseMobileAutomationTest.class.getName());
	protected MobileConfigurationVO mobileConfigurationVO = null;

	protected static Map<String, AppiumDriver<WebElement>> driversMap = new HashMap<String, AppiumDriver<WebElement>>();

	protected static Properties testDataProp = null;
	protected static Properties expectedAssertionsProp = null;

	protected AppiumDriver<WebElement> driver = null;

	protected static  final String TUTOR_MOBILE_NUMBER = System.getProperty("chat_tutor_mobile_number");
	protected static final String STUDENTONE_MOBILE_NUMBER = System.getProperty("chat_studentOne_mobile_number");
	protected static final String STUDENTTWO_MOBILE_NUMBER = System.getProperty("chat_studentTwo_mobile_number");
	protected static final String FACULTYONE_MOBILE_NUMBER = System.getProperty("chat_facultyOne_mobile_number");
	protected static final String FACULTYTWO_MOBILE_NUMBER = System.getProperty("chat_facultyTwo_mobile_number");
	protected static final String PARENT_MOBILE_NUBMER = System.getProperty("chat_parent_mobile_number");
	
	public enum SCREEN_ID {
		LOGIN_PAGE, NONE_OF_THE_ABOVE, INFORMATION_ICON, CLASSPLUS_LOGIN, VERIFY_MOBILE_NUMBER, BATCHES_PAGE,
		OVERVIEW_PAGE, BATCH_TIMINGS_PAGE, ATTENDANCE_TAB, PROFILE_VIEW_PAGE, UPLOAD_PHOTO, MENU_BAR, SETTINGS_PAGE,
		SIGNOUT_POPUP
	}

	@BeforeSuite(groups = "sanity")
	public void initApplication() {
		logger.debug("Inside init Application");

		if (testDataProp == null) {
			FileReader testDataReader = null;
			FileReader assertionsReader = null;

			try {

				testDataReader = new FileReader("src/main/resources/testdata.properties");
				assertionsReader = new FileReader("src/main/resources/expectedassertions.properties");

				testDataProp = new Properties();
				testDataProp.load(testDataReader);

				expectedAssertionsProp = new Properties();
				expectedAssertionsProp.load(assertionsReader);

			} catch (IOException e) {
				e.printStackTrace();
			} finally {
				try {

					testDataReader.close();
					assertionsReader.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
		}

	}

	protected synchronized void initMobileDriver(MobileConfigurationVO mobileConfigurationVO)
			throws MalformedURLException {

		logger.info("Starting of method initMobileDriver");

		// AppiumDriver<WebElement> driver = null;

		DesiredCapabilities cap = new DesiredCapabilities();

		cap.setCapability("deviceName", mobileConfigurationVO.getDeviceName());
		cap.setCapability("udid", mobileConfigurationVO.getUdId());
		cap.setCapability("platformName", mobileConfigurationVO.getPlatformName());
		cap.setCapability("platformVersion", mobileConfigurationVO.getPlatformVersion());
		cap.setCapability("autoAcceptAlerts", "true");
		cap.setCapability(MobileCapabilityType.NEW_COMMAND_TIMEOUT, 1000);
		// cap.setCapability("isHeadless", true);

		// cap.setCapability("automationName", "uiautomator2");
		// cap.setCapability("noRest", true);

		/*
		 * cap.setCapability("appPackage", "co.classplus.app");
		 * cap.setCapability("appActivity",
		 * "co.classplus.app.ui.common.splash.KSplashActivity");
		 */

		cap.setCapability("appPackage", "co.classplus.app.test");
		//cap.setCapability("appPackage", "co.classplus.learn");
		cap.setCapability("appActivity", "co.classplus.app.ui.common.splash.KSplashActivity");

		//driver = new AppiumDriver<WebElement>(new URL("http://192.168.217.78:4723/wd/hub"), cap);
		driver = new AppiumDriver<WebElement>(new URL("http://localhost:4723/wd/hub"), cap);
		//http://192.168.217.78/lab-b2btesters

		// VPN SEtUP URL
		// driver = new AppiumDriver<WebElement>(new
		// URL("http://192.168.217.78:4723/wd/hub"), cap);

		driversMap.put(mobileConfigurationVO.getUdId(), driver);

		logger.info("Ending of method initMobileDriver");
	}

	protected synchronized AppiumDriver<WebElement> getMobileDriver(String driverKey) throws Exception {
		logger.info("Starting of method getMobileDriver");

		AppiumDriver<WebElement> driver = null;
		driver = (AppiumDriver<WebElement>) driversMap.get(driverKey);

		// Use existing driver
		if (driver == null) {
			logger.error("Driver not initialized, Please call initDriver Method. Before calling getDriver ");
			throw new Exception("Drivier not initialized");
		}

		// Otherwise create new driver
		logger.info("Ending of method getMobileDriver");
		return driver;
	}

	protected synchronized void quitMobileDriver(String driverKey) {
		logger.info("Starting of method quitDriver in BaseMobileAutomationTest ");

		AppiumDriver<WebElement> driver = null;

		driver = (AppiumDriver<WebElement>) driversMap.get(driverKey);
		try {
			if (driver != null) {
				driver.quit();
				driver = null;

			}
		} catch (Exception ex) {
			logger.error(ex.getMessage());
			driver = null;
		}
		logger.info("Ending of method quitDriver in BaseMobileAutomationTest");
	}
}
