package com.classplusapp.mobile.chat.tests.login;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.classplusapp.mobile.chat.pages.login.VisualComparisionPage;
import com.classplusapp.vo.MobileConfigurationVO;


public class VisualComparisionsTest extends BaseMobileAutomationTest {
	

	private VisualComparisionPage visualComparisionPage = null;

	public static final Logger logger = Logger.getLogger(VisualComparisionsTest.class.getName());

	@BeforeClass
	@Parameters({ "deviceName", "udid", "platformName", "platformVersion" })
	public void initClass(String deviceName, String udid, String platformName, String platformVersion)
			throws Exception {
		logger.info("Starting of initClass method in VisualComparisionsTest");
		MobileConfigurationVO mobileConfigurationVO = new MobileConfigurationVO(deviceName, udid, platformName,
				platformVersion);
		this.initMobileDriver(mobileConfigurationVO);
		this.visualComparisionPage = new VisualComparisionPage(this.getMobileDriver(udid));
		logger.info("Ending of initClass method in VisualComparisionsTest");
	}
	
	@Parameters({ "expected", "deviceName", "udid", "screenId" })
	@Test(priority = 1, description = "Login screen visual testcomparision")
	public void loginPageVisualTest(double expected, String deviceName, String udid,
			@Optional("LOGIN_PAGE") String screenId) throws Exception {

		logger.info("Starting of loginPageVisualTest method");

		visualComparisionPage.visualComparision(SCREEN_ID.LOGIN_PAGE, deviceName);

		double actual = visualComparisionPage.visualDifference(SCREEN_ID.LOGIN_PAGE, deviceName);

		if (actual < expected) {
			actual = expected;
		}

		Assert.assertEquals(actual, expected);

		logger.info("Ending of loginPageVisualTest method");
	}
	
	@Parameters({ "expected", "deviceName", "udid", "screenId" })
	@Test(priority = 2, description = "Popup visual testcomparision")
	public void popupVisualTest(double expected, String deviceName, String udid,
			@Optional("NONE_OF_THE_ABOVE") String screenId) throws Exception {

		logger.info("Starting of popupVisualTest method");

		visualComparisionPage.visualComparision(SCREEN_ID.NONE_OF_THE_ABOVE, deviceName);

		double actual = visualComparisionPage.visualDifference(SCREEN_ID.NONE_OF_THE_ABOVE, deviceName);

		if (actual < expected) {
			actual = expected;
		}

		Assert.assertEquals(actual, expected);

		logger.info("Ending of popupVisualTest method");
	}

	@Parameters({ "expected", "deviceName", "udid", "screenId" })
	@Test(priority = 3, description = "Login screen visual testcomparision")
	public void MobileNumberVisualTest(double expected, String deviceName, String udid,
			@Optional("CLASSPLUS_LOGIN") String screenId) throws Exception {

		logger.info("Starting of MobileNumberVisualTest method");

		visualComparisionPage.visualComparision(SCREEN_ID.CLASSPLUS_LOGIN, deviceName);

		double actual = visualComparisionPage.visualDifference(SCREEN_ID.CLASSPLUS_LOGIN, deviceName);

		if (actual < expected) {
			actual = expected;
		}

		Assert.assertEquals(actual, expected);

		logger.info("Ending of MobileNumberVisualTest method");
	}

	@Parameters({ "expected", "deviceName", "udid", "screenId" })
	@Test(priority = 4, description = "Verify Mobile Number Page visual testcomparision")
	public void verifyOTPVisualTest(double expected, String deviceName, String udid,
			@Optional("VERIFY_MOBILE_NUMBER") String screenId) throws Exception {

		logger.info("Starting of verifyOTPVisualTest method");

		visualComparisionPage.visualComparision(SCREEN_ID.VERIFY_MOBILE_NUMBER, deviceName);

		double actual = visualComparisionPage.visualDifference(SCREEN_ID.VERIFY_MOBILE_NUMBER, deviceName);

		if (actual < expected) {
			actual = expected;
		}

		Assert.assertEquals(actual, expected);

		logger.info("Ending of verifyOTPVisualTest method");
	}
	
	@Parameters({ "expected", "deviceName", "udid", "screenId" })
	@Test(priority = 5, description = "Batches Page visual testcomparision")
	public void batchesPageVisualTest(double expected, String deviceName, String udid,
			@Optional("BATCHES_PAGE") String screenId) throws Exception {

		logger.info("Starting of batchesPageVisualTest method");

		visualComparisionPage.visualComparision(SCREEN_ID.BATCHES_PAGE, deviceName);

		double actual = visualComparisionPage.visualDifference(SCREEN_ID.BATCHES_PAGE, deviceName);

		if (actual < expected) {
			actual = expected;
		}

		Assert.assertEquals(actual, expected);

		logger.info("Ending of batchesPageVisualTest method");
	}
	
	@Parameters({ "expected", "deviceName", "udid", "screenId" })
	@Test(priority = 6, description = "Overview Page visual testcomparision")
	public void overviewPageVisualTest(double expected, String deviceName, String udid,
			@Optional("OVERVIEW_PAGE") String screenId) throws Exception {

		logger.info("Starting of overviewPageVisualTest method");

		visualComparisionPage.visualComparision(SCREEN_ID.OVERVIEW_PAGE, deviceName);

		double actual = visualComparisionPage.visualDifference(SCREEN_ID.OVERVIEW_PAGE, deviceName);

		if (actual < expected) {
			actual = expected;
		}

		Assert.assertEquals(actual, expected);

		logger.info("Ending of overviewPageVisualTest method");
	}
	
	@Parameters({ "expected", "deviceName", "udid", "screenId" })
	@Test(priority = 7, description = "Batches Timings visual testcomparision")
	public void batchesTimingsVisualTest(double expected, String deviceName, String udid,
			@Optional("BATCH_TIMINGS_PAGE") String screenId) throws Exception {

		logger.info("Starting of batchesTimingsVisualTest method");

		visualComparisionPage.visualComparision(SCREEN_ID.BATCH_TIMINGS_PAGE, deviceName);

		double actual = visualComparisionPage.visualDifference(SCREEN_ID.BATCH_TIMINGS_PAGE, deviceName);

		if (actual < expected) {
			actual = expected;
		}

		Assert.assertEquals(actual, expected);

		logger.info("Ending of batchesTimingsVisualTest method");
	}
	
	@Parameters({ "expected", "deviceName", "udid", "screenId" })
	@Test(priority = 8, description = "Attendance Tab visual testcomparision")
	public void attendanceTabVisualTest(double expected, String deviceName, String udid,
			@Optional("ATTENDANCE_TAB") String screenId) throws Exception {

		logger.info("Starting of attendanceTabVisualTest method");

		visualComparisionPage.visualComparision(SCREEN_ID.ATTENDANCE_TAB, deviceName);

		double actual = visualComparisionPage.visualDifference(SCREEN_ID.ATTENDANCE_TAB, deviceName);

		if (actual < expected) {
			actual = expected;
		}

		Assert.assertEquals(actual, expected);

		logger.info("Ending of attendanceTabVisualTest method");
	}

	@Parameters({ "expected", "deviceName", "udid", "screenId" })
	@Test(priority = 9, description = "Menu Bar visual testcomparision")
	public void menuBarVisualTest(double expected, String deviceName, String udid,
			@Optional("MENU_BAR") String screenId) throws Exception {

		logger.info("Starting of menuBarVisualTest method");

		visualComparisionPage.visualComparision(SCREEN_ID.MENU_BAR, deviceName);

		double actual = visualComparisionPage.visualDifference(SCREEN_ID.MENU_BAR, deviceName);

		if (actual < expected) {
			actual = expected;
		}

		Assert.assertEquals(actual, expected);

		logger.info("Ending of menuBarVisualTest method");
	}

	@Parameters({ "expected", "deviceName", "udid", "screenId" })
	@Test(priority = 10, description = "Settings Page visual testcomparision")
	public void settingsPageVisualTest(double expected, String deviceName, String udid,
			@Optional("SETTINGS_PAGE") String screenId) throws Exception {

		logger.info("Starting of settingsPageVisualTest method");

		visualComparisionPage.visualComparision(SCREEN_ID.SETTINGS_PAGE, deviceName);

		double actual = visualComparisionPage.visualDifference(SCREEN_ID.SETTINGS_PAGE, deviceName);

		if (actual < expected) {
			actual = expected;
		}

		Assert.assertEquals(actual, expected);

		logger.info("Ending of settingsPageVisualTest method");
	}

	@Parameters({ "expected", "deviceName", "udid", "screenId" })
	@Test(priority = 11, description = "Signout Popup visual testcomparision")
	public void signOutPopupVisualTest(double expected, String deviceName, String udid,
			@Optional("SIGNOUT_POPUP") String screenId) throws Exception {

		logger.info("Starting of signOutPopupVisualTest method");

		visualComparisionPage.visualComparision(SCREEN_ID.SIGNOUT_POPUP, deviceName);

		double actual = visualComparisionPage.visualDifference(SCREEN_ID.SIGNOUT_POPUP, deviceName);

		if (actual < expected) {
			actual = expected;
		}

		Assert.assertEquals(actual, expected);

		logger.info("Ending of signOutPopupVisualTest method");
	}

	@Parameters({ "expected", "deviceName", "udid", "screenId" })
	@Test(priority = 12, description = "View Profile visual testcomparision")
	public void viewProfileVisualTest(double expected, String deviceName, String udid,
			@Optional("PROFILE_VIEW_PAGE") String screenId) throws Exception {

		logger.info("Starting of viewProfileVisualTest method");

		visualComparisionPage.visualComparision(SCREEN_ID.PROFILE_VIEW_PAGE, deviceName);

		double actual = visualComparisionPage.visualDifference(SCREEN_ID.PROFILE_VIEW_PAGE, deviceName);

		if (actual < expected) {
			actual = expected;
		}

		Assert.assertEquals(actual, expected);

		logger.info("Ending of viewProfileVisualTest method");
	}

	@Parameters({ "expected", "deviceName", "udid", "screenId" })
	@Test(priority = 13, description = "Upload Photo visual testcomparision")
	public void uploadPhotoVisualTest(double expected, String deviceName, String udid,
			@Optional("UPLOAD_PHOTO") String screenId) throws Exception {

		logger.info("Starting of uploadPhotoVisualTest method");

		visualComparisionPage.visualComparision(SCREEN_ID.UPLOAD_PHOTO, deviceName);

		double actual = visualComparisionPage.visualDifference(SCREEN_ID.UPLOAD_PHOTO, deviceName);

		if (actual < expected) {
			actual = expected;
		}

		Assert.assertEquals(actual, expected);

		logger.info("Ending of uploadPhotoVisualTest method");
	}
}
