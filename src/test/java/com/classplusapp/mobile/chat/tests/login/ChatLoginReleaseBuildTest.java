package com.classplusapp.mobile.chat.tests.login;

import org.apache.log4j.Logger;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import com.classplusapp.mobile.chat.pages.login.ChatLoginPage;
import com.classplusapp.mobile.chat.pages.login.ChatLoginRelaseBuildPage;
import com.classplusapp.mobile.chat.util.Constants;
import com.classplusapp.vo.MobileConfigurationVO;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

@Epic("Chats  Login")
@Feature("Login")
public class ChatLoginReleaseBuildTest extends BaseMobileAutomationTest {
	public static final Logger logger = Logger.getLogger(ChatLoginReleaseBuildTest.class.getName());
	ChatLoginRelaseBuildPage tutorLoginPage = null;

	@BeforeClass
	@Parameters({ "deviceName1", "udid1", "platformName1", "platformVersion1" })
	public void LoginClass(String deviceName1, String udid1, String platformName1, String platformVersion1) throws Exception {
		logger.info("Starting of LoginClass method in LoginTest");

		MobileConfigurationVO mobileConfigurationVO = new MobileConfigurationVO(deviceName1, udid1, platformName1,platformVersion1);
		this.initMobileDriver(mobileConfigurationVO);

		this.tutorLoginPage = new ChatLoginRelaseBuildPage(this.getMobileDriver(udid1));

		logger.info("Ending of LoginClass method in LoginTest");
	}

	//@Test(priority = 1, description = "Verify Change Environment in CLP-Staging")
	@Severity(SeverityLevel.BLOCKER)
	@Description("Test Description: Verify Change Environment in CLP-Staging")
	@Story("Verify Change Environment in CLP-Staging")
	public void testChangeEnvironment() {
		logger.info("Starting of testChangeEnvironment method ");

//		stry {
			tutorLoginPage.clickOnImgInfo();

			// Assertion for 1-clp.staging Page Title
		/*	String lblClpStaging = tutorLoginPage.getLblClpStagingText();
			Assert.assertEquals(lblClpStaging, expectedAssertionsProp.getProperty(Constants.CLP_STAGING_TXT));*/
			
			tutorLoginPage.clickOnChangeEnvironmentButton();

			// Assertion for LoginOrSignUp Page Title
		/*	String lblLoginOrSignUp = tutorLoginPage.getLblLoginOrSignUpText();
			Assert.assertEquals(lblLoginOrSignUp, expectedAssertionsProp.getProperty(Constants.LOGIN_OR_SIGNUP_TXT));*/

//		} catch (Exception e) {
//			Assert.fail("Exception occured while testing  Change Environment : " + e.getMessage());
//			logger.error("Error occured while testing Change Environment ", e);
//		}

		logger.info("Ending of testChangeEnvironment method");
	}

	@Test(priority = 2, description = " Verify Login With Valid Number in Login or SignUp Page")
	@Severity(SeverityLevel.BLOCKER)
	@Description("Test Description:  Verify Login With Valid Number in Login or SignUp Page")
	@Story("Verify Login With Valid Number in Login or SignUp")
	public void testLoginWithValidNumber() {
		logger.info("Starting of testLoginWithValidNumber method");

		try {
			tutorLoginPage.setMobileNumber(TUTOR_MOBILE_NUMBER);

			// Assertion for Verify Your Mobile Number Page Title
			String lblverifyNumber = tutorLoginPage.getLblVerifyNumberText();
			Assert.assertEquals(lblverifyNumber, expectedAssertionsProp.getProperty(Constants.VERIFY_YOUR_MOBILE_NUMBER_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing  Login With Valid Number : " + e.getMessage());
			logger.error("Error occured while testing Login With Valid Number", e);
		}

		logger.info("Ending of testLoginWithValidNumber method");
	}

	@Parameters({ "otp" })
	@Test(priority = 3, description = "Verify OTP")
	@Severity(SeverityLevel.BLOCKER)
	@Description("Test Description: Verify OTP")
	@Story("Verify OTP")
	public void testVerifyOTP(String otp) {
		logger.info("Starting of testOTPVerify method");

		try {
			tutorLoginPage.setOTP(otp);

			// Assertion for CongratesInfo PopUp Page Info
			String lblCongratesInfoPopUp = tutorLoginPage.getLblPopUpDescriptionText();
			Assert.assertEquals(lblCongratesInfoPopUp, expectedAssertionsProp.getProperty(Constants.CONGRATES_INFO_POPUP_TXT));

			//tutorLoginPage.clickOnCloseButton();

			// Assertion for btnClose in PopUp Page Info
		/*	String btnClose = tutorLoginPage.getLblHomeTitleText();
			Assert.assertEquals(btnClose, expectedAssertionsProp.getProperty("homePage.title"));*/
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing Verify OTP : " + e.getMessage());
			logger.error("Error occured while testing  Verify OTP ", e);
		}

		logger.info("Ending of testOTPVerify method");
	}
	@Parameters({ "udid1" })
	@AfterClass
	public void quitDriver(String udid1) {
		logger.info("Starting of quitDriver method in LoginTest");
		try {
			quitMobileDriver(udid1);
		} catch (Exception e) {
			logger.error("Error occured while testing quitDriver", e);
		}
		logger.info("Ending of quitDriver method in LoginTest"); 
	}
}
