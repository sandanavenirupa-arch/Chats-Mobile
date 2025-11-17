package com.classplusapp.mobile.chat.tests.faculty;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.classplusapp.mobile.chat.pages.login.ChatLoginPage;
import com.classplusapp.mobile.chat.pages.tutor.StartBroadCastPage;
import com.classplusapp.mobile.chat.tests.login.BaseMobileAutomationTest;
import com.classplusapp.mobile.chat.util.Constants;
import com.classplusapp.vo.MobileConfigurationVO;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

@Epic("Send Broadcast Message By Faculty")
@Feature("Start a BroadCast")
public class StartBroadCastTest extends BaseMobileAutomationTest {
	private ChatLoginPage facultyLoginPage = null;
	private StartBroadCastPage startBroadCastPage = null;

	public static final Logger logger = Logger.getLogger(StartBroadCastTest.class.getName());

	@BeforeClass(groups = "sanity")
	@Parameters({ "otp", "deviceName1", "udid1", "platformName1", "platformVersion1" })
	public void initStartBroadCastClass(String otp, String deviceName1, String udid1, String platformName1,
			String platformVersion1) throws Exception {
		logger.info("Starting of initStartBroadCastClass method in ChatsLoginTest");

		MobileConfigurationVO mobileConfigurationVO = new MobileConfigurationVO(deviceName1, udid1, platformName1,
				platformVersion1);
		this.initMobileDriver(mobileConfigurationVO);

		this.facultyLoginPage = new ChatLoginPage(this.getMobileDriver(udid1));
		this.facultyLoginPage.loginToClassplusUsingMobileNumber(FACULTYONE_MOBILE_NUMBER, otp);

		this.startBroadCastPage = new StartBroadCastPage(this.getMobileDriver(udid1));

		logger.info("Ending of initStartBroadCastClass method in ChatsLoginTest");
	}

	@Test(priority = 1, description = "Verify Chats in Home Page", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Chats in Home Page")
	@Story("Verify Chats in Home Page")
	public void testBottomNavigationChats() {
		logger.info("Starting of testBottomNavigationChats method");

		try {
			startBroadCastPage.clickOnChatsTab();

			// Assertion for label Chats in Home Page
			String lblChats = startBroadCastPage.getChatsTxt();
			Assert.assertEquals(lblChats, expectedAssertionsProp.getProperty(Constants.CHATS_LABEL_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing  Bottom Navigation Chats : " + e.getMessage());
			logger.error("Error occured while testing  Bottom Navigation Chats", e);
		}
		logger.info("Ending of testBottomNavigationChats method");
	}

	@Test(priority = 2, description = "Start a BroadCast in MoreOptions", groups = "sanity")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Start a BroadCast in MoreOptions")
	@Story("Verify Start a BroadCast")
	public void testStartBroadCast() {
		logger.info("Starting of testStartBroadCast method");
		try {
			startBroadCastPage.clickOnMoreOptionsFAB();

			startBroadCastPage.clickOnStartBroadCast();

			// Assertion for Title Select Recipients
			String lblSelectRecepientt = startBroadCastPage.getSelectRecepientTitleTxt();
			Assert.assertEquals(lblSelectRecepientt,
					expectedAssertionsProp.getProperty(Constants.SELECT_RECEPIENT_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Start a BroadCast in MoreOptions : " + e.getMessage());
			logger.error("Error occured while testing Start a BroadCast in MoreOptions", e);
		}
		logger.info("Ending of testStartBroadCast method");
	}

	@Test(priority = 4, description = "Verify selected list green dot or not if online in Start a broadcast Page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify selected list  green dot or not if online in Start a broadcast Pagee")
	@Story("Verify selected list  green dot or not if online in Start a broadcast Page")
	public void testGreenDotInStartBroadCastByFaculty() {
		logger.info("Starting of testGreenDotInStartBroadCastByFaculty method");

		try {
		//	startBroadCastPage.clickOnSearchElementInSelectRecepients();
			Assert.assertFalse(startBroadCastPage.getNoGreenColorDisplayed());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing selected list green dot or not if online : " + e.getMessage());
			logger.error("Error occured while testing selected list green dot or not if online ", e);
		}

		logger.info("Ending of testGreenDotInStartBroadCastByFaculty method");
	}

	@Test(priority = 4, description = "Select Rcepients in Start a BroadCast", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Select Rcepients in Start a BroadCast")
	@Story("Verify Select Rcepients")
	public void testSelectRecepients() {
		logger.info("Starting of testSelectRecepients method");
		try {
			startBroadCastPage
					.clickOnSelectRecipientsFacultyEnd(testDataProp.getProperty(Constants.SELECT_PECIPIENT_FACULTY));
			startBroadCastPage.clickOnNextButton();

			// Assertion for label in Start a BroadCast Page Title
			String lblStartBroadCast = startBroadCastPage.getLblStartBroadCastTitleText();
			Assert.assertEquals(lblStartBroadCast,
					expectedAssertionsProp.getProperty(Constants.START_BROAD_CAST_TITLE_TXT));

			startBroadCastPage.clickOnAddRecipientsFacultyEnd();
			startBroadCastPage.clickOnSelectAllLabel();
			startBroadCastPage.clickOnNextButton();

			// Assertion for label in Start a BroadCast Page Title
			String lblStartBroadCast1 = startBroadCastPage.getLblStartBroadCastTitleText();
			Assert.assertEquals(lblStartBroadCast1,
					expectedAssertionsProp.getProperty(Constants.START_BROAD_CAST_TITLE_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Select Recepients : " + e.getMessage());
			logger.error("Error occured while testing  Select Recepients", e);
		}

		logger.info("Ending of testSelectRecepients method");
	}

	@Test(priority = 5, description = "Vderify Sending  Broadcast Message", groups = "sanity")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:derify Sending  Broadcast Message")
	@Story("Verify Sending On Start a BroadCast Message")
	public void testSendStartBroadCast() {
		logger.info("Starting of testSendStartBroadCast method");
		try {
			// startBroadCastPage.sendBroadCastDocument();
			startBroadCastPage.setTextMessage(testDataProp.getProperty(Constants.SEND_TEXT_MESSAGE));

			// Assertion for label Home Page Title
			String lblHomeTitle = startBroadCastPage.getLblHomeTitleText();
			Assert.assertEquals(lblHomeTitle, expectedAssertionsProp.getProperty(Constants.HOME_PAGE_TITLE_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing  Send Start Broadcast : " + e.getMessage());
			logger.error("Error occured while testing  Send Start Broadcast", e);
		}

		logger.info("Ending of testSendStartBroadCast method");
	}

	@Parameters({ "udid1" })
	@AfterClass(groups = "sanity")
	public void quitDriver(String udid1) {
		logger.info("Starting of quitDriver method");
		try {
			quitMobileDriver(udid1);
		} catch (Exception e) {
			logger.error("Error occured while testing quitDriver", e);
		}
		logger.info("Ending of quitDriver method");
	}
}
